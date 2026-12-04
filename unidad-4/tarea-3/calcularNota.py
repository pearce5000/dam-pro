#!/usr/bin/env python3
"""Calcula la nota con los XML de Surefire y la revisión docente de Javadoc."""

from decimal import Decimal, ROUND_HALF_UP
import json
from pathlib import Path
import re
import sys
import xml.etree.ElementTree as ET


CRITERIOS = {
    "clases": "Descripción de clases, @author y @version",
    "constructoresYMetodos": "Descripción de constructores y métodos exigidos",
    "parametrosYRetornos": "Etiquetas @param y @return",
    "validaciones": "Etiquetas @throws de las validaciones",
}
PUNTOS_TESTS = Decimal("0.80")
PUNTOS_CRITERIO = Decimal("0.05")
DOS_DECIMALES = Decimal("0.01")


def cargarJson(ruta):
    return json.loads(ruta.read_text(encoding="utf-8"))


def redondear(puntos):
    return puntos.quantize(DOS_DECIMALES, rounding=ROUND_HALF_UP)


def mostrar(puntos):
    return str(redondear(puntos)).replace(".", ",")


def leerRubrica(base):
    rubrica = cargarJson(base / "rubrica.json")
    rangos = {3: range(1, 11), 4: range(11, 21)}
    numeroTarea = rubrica["tarea"]
    bloques = rubrica["misiones"]
    if numeroTarea not in rangos or [bloque["mision"] for bloque in bloques] != list(rangos[numeroTarea]):
        raise ValueError("La rúbrica debe contener las diez misiones de la tarea en orden.")
    for bloque in bloques:
        mision = bloque["mision"]
        nombres = bloque["tests"]
        modulo = "cliente" if mision == 20 else "misiones"
        clase = f"ies.puerto.es.mision{mision}.Mision{mision}Test"
        if (bloque["modulo"] != modulo or bloque["claseTest"] != clase or not nombres
                or len(nombres) != len(set(nombres))
                or any(not re.fullmatch(r"[a-z][A-Za-z0-9]*", nombre) for nombre in nombres)):
            raise ValueError(f"Rúbrica inválida para la misión {mision}.")
    return rubrica


def leerJavadoc(base, bloques):
    revision = cargarJson(base / "javadoc-nota.json")
    esperadas = {str(bloque["mision"]) for bloque in bloques}
    if set(revision) != esperadas:
        raise ValueError("La revisión de Javadoc debe contener una entrada por misión.")
    for mision, criterios in revision.items():
        if set(criterios) != set(CRITERIOS) or any(
            estado not in {"OK", "NO", "PENDIENTE"} for estado in criterios.values()
        ):
            raise ValueError(f"Revisión inválida para la misión {mision}. Usa OK, NO o PENDIENTE.")
    return revision


def rutaInforme(base, bloque):
    return (base / bloque["modulo"] / "target" / "surefire-reports"
            / f'TEST-{bloque["claseTest"]}.xml')


def leerResultados(ruta, bloque):
    estados = dict.fromkeys(bloque["tests"], "ausente")
    if not ruta.is_file():
        return estados
    for caso in ET.parse(ruta).getroot().iter("testcase"):
        nombre = caso.get("name", "").removesuffix("()")
        if caso.get("classname") != bloque["claseTest"] or nombre not in estados:
            continue
        if estados[nombre] != "ausente":
            estados[nombre] = "duplicado"
            continue
        hijos = {hijo.tag for hijo in caso}
        if hijos.intersection({"error", "flakyError", "rerunError"}):
            estados[nombre] = "error"
        elif hijos.intersection({"failure", "flakyFailure", "rerunFailure"}):
            estados[nombre] = "fallido"
        elif "skipped" in hijos:
            estados[nombre] = "omitido"
        else:
            estados[nombre] = "superado"
    return estados


def calcularNota(base):
    rubrica = leerRubrica(base)
    bloques = rubrica["misiones"]
    revision = leerJavadoc(base, bloques)
    if not any(rutaInforme(base, bloque).is_file() for bloque in bloques):
        raise FileNotFoundError(
            "Faltan los XML oficiales. Ejecuta mvn clean verify -Dmaven.test.failure.ignore=true."
        )

    desglose = []
    total = Decimal(0)
    for bloque in bloques:
        mision = bloque["mision"]
        estados = leerResultados(rutaInforme(base, bloque), bloque)
        cantidad = len(estados)
        superados = sum(estado == "superado" for estado in estados.values())
        minimo = (4 * cantidad + 4) // 5
        criterios = revision[str(mision)]
        javadocPuntua = superados >= minimo
        funcionamiento = PUNTOS_TESTS * superados / cantidad
        javadoc = PUNTOS_CRITERIO * sum(estado == "OK" for estado in criterios.values()) if javadocPuntua else Decimal(0)
        subtotal = funcionamiento + javadoc
        total += subtotal
        desglose.append({
            "mision": mision,
            "titulo": bloque["titulo"],
            "pruebasOficiales": cantidad,
            "superados": superados,
            "umbralJavadoc": minimo,
            "javadocPuntua": javadocPuntua,
            "tests": estados,
            "criteriosJavadoc": criterios,
            "funcionamiento": str(redondear(funcionamiento)),
            "javadoc": str(redondear(javadoc)),
            "total": str(redondear(subtotal)),
        })

    return {
        "tarea": rubrica["tarea"],
        "pruebasOficiales": sum(mision["pruebasOficiales"] for mision in desglose),
        "superados": sum(mision["superados"] for mision in desglose),
        "notaSobreDiez": str(redondear(total)),
        "javadocPendiente": any(
            "PENDIENTE" in mision["criteriosJavadoc"].values() for mision in desglose
        ),
        "misiones": desglose,
    }


def guardarInforme(destino, informe):
    filas = [
        f'# Corrección · Unidad 4 · Tarea {informe["tarea"]}', "",
        "| Misión | Pruebas | Funcionamiento / 0,80 | Javadoc / 0,20 | Total / 1,00 |",
        "|---|---:|---:|---:|---:|",
    ]
    for mision in informe["misiones"]:
        filas.append(
            f'| {mision["mision"]}. {mision["titulo"]} | {mision["superados"]}/{mision["pruebasOficiales"]} | '
            f'{mostrar(Decimal(mision["funcionamiento"]))} | {mostrar(Decimal(mision["javadoc"]))} | '
            f'{mostrar(Decimal(mision["total"]))} |'
        )
    nota = mostrar(Decimal(informe["notaSobreDiez"]))
    etiqueta = "Nota provisional" if informe["javadocPendiente"] else "Nota final"
    filas += ["", f'**Pruebas superadas {informe["superados"]}/{informe["pruebasOficiales"]}**',
              "", f"**{etiqueta} {nota}/10,00**"]
    if informe["javadocPendiente"]:
        filas += ["", "Quedan criterios de Javadoc pendientes de revisión. Provisionalmente aportan cero puntos."]

    for mision in informe["misiones"]:
        filas += ["", f'## Misión {mision["mision"]} · {mision["titulo"]}', "",
                  "| Test | Resultado |", "|---|---|"]
        filas += [f"| `{nombre}()` | {estado} |" for nombre, estado in mision["tests"].items()]
        minimo = mision["umbralJavadoc"]
        cantidad = mision["pruebasOficiales"]
        estadoJavadoc = "Javadoc puntuable." if mision["javadocPuntua"] else "Javadoc sin puntuación."
        filas += ["", f"{estadoJavadoc} Umbral: {minimo}/{cantidad} pruebas.", ""]
        filas += [f"- {CRITERIOS[clave]} — {estado}" for clave, estado in mision["criteriosJavadoc"].items()]

    destino.mkdir(parents=True, exist_ok=True)
    (destino / "nota.md").write_text("\n".join(filas) + "\n", encoding="utf-8")
    (destino / "nota.json").write_text(json.dumps(informe, ensure_ascii=False, indent=2) + "\n", encoding="utf-8")
    print(f"{etiqueta}: {nota}/10,00. Consulta {destino / 'nota.md'}.")


if __name__ == "__main__":
    base = Path(__file__).resolve().parent
    try:
        guardarInforme(base / "correccion", calcularNota(base))
    except (OSError, ValueError, KeyError, TypeError, ET.ParseError) as error:
        print(f"No se pudo calcular la nota: {error}", file=sys.stderr)
        sys.exit(1)

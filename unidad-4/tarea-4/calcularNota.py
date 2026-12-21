#!/usr/bin/env python3
"""Lee exclusivamente los tests oficiales y genera nota provisional o definitiva."""
from pathlib import Path
from decimal import Decimal as D, ROUND_HALF_UP
import json, xml.etree.ElementTree as ET
from evaluarJavaDoc import revisar
BASE=Path(__file__).resolve().parent

def calcular(base=BASE):
    rub=json.loads((base/'rubrica.json').read_text(encoding='utf8'))
    manual=json.loads((base/'javadoc-nota.json').read_text(encoding='utf8'))
    oficiales={(b['clase'],n) for b in rub for n in b['tests']}
    if len(oficiales)!=100 or sum(D(str(b['peso'])) for b in rub)!=10 or any(len(b['tests'])!=10 for b in rub):
        raise ValueError('Rúbrica inválida')
    fuentes=list((base/'src').rglob('*.java'))+[base/'pom.xml',base/'rubrica.json']
    fecha=max(p.stat().st_mtime for p in fuentes)
    estados={}; avisos=[]
    for p in sorted((base/'target/surefire-reports').glob('TEST-*.xml')):
        if p.stat().st_mtime<fecha:
            avisos.append('Informe antiguo ignorado: '+p.name); continue
        try: raiz=ET.parse(p).getroot()
        except (ET.ParseError,OSError): avisos.append('Informe ilegible: '+p.name);continue
        for c in raiz.iter('testcase'):
            k=(c.get('classname'),c.get('name','').removesuffix('()'))
            if k not in oficiales:continue
            ok=not any(h.tag.split('}')[-1] in ('failure','error','skipped') for h in c)
            estados[k]=estados.get(k,True) and ok
    if not estados:avisos.append('No hay resultados oficiales recientes. Ejecuta mvn clean verify -Pnota.')
    filas=[]; provisional=False
    for b in rub:
        n=sum(estados.get((b['clase'],t),False) for t in b['tests']); peso=D(str(b['peso']))
        auto=revisar(base,b); criterios={}; pendientes=[]
        for k,v in auto.items():
            m=manual.get(b['paquete'],{}).get(k,'PENDIENTE')
            if m not in ('OK','NO','PENDIENTE'):raise ValueError('Estado JavaDoc inválido')
            criterios[k]=v if m=='PENDIENTE' else m=='OK'
            if m=='PENDIENTE':pendientes.append(k)
        provisional |= bool(pendientes)
        f=peso*D('.8')*n/10; d=peso*D('.2')*sum(criterios.values())/4 if n>=8 else D(0)
        filas.append(dict(ejercicio=b['paquete'],tests=n,peso=str(peso),funcionamiento=str(f),javadoc=str(d),nota=str(f+d),criterios=criterios,pendientes=pendientes))
    total=sum(D(b['nota']) for b in filas).quantize(D('.01'),rounding=ROUND_HALF_UP)
    return dict(nota=str(total),provisional=provisional,tests=sum(b['tests'] for b in filas),ejercicios=filas,avisos=avisos)

def main():
    inf=calcular(); out=BASE/'correccion';out.mkdir(exist_ok=True)
    lines=['# Nota '+('provisional' if inf['provisional'] else 'definitiva'),'',f"**{inf['nota']}/10 · {inf['tests']}/100 tests**",'', '| Ejercicio | Tests | Funcionamiento | JavaDoc | Nota |','|---|---:|---:|---:|---:|']
    for b in inf['ejercicios']:lines.append(f"| {b['ejercicio']} | {b['tests']}/10 | {b['funcionamiento']} | {b['javadoc']} | {b['nota']} |")
    lines+=['','JavaDoc automático orientativo hasta revisión docente.','']+inf['avisos']; txt='\n'.join(lines)+'\n'
    (out/'nota.md').write_text(txt,encoding='utf8');(out/'nota.json').write_text(json.dumps(inf,ensure_ascii=False,indent=2),encoding='utf8');print(txt)
if __name__=='__main__':main()

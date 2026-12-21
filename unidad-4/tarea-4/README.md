# Unidad 4 · Tarea 4 · El universo de los objetos

![Portada](assets/images/portada.svg)

**1.º DAM · Programación · Trabajo individual en casa**

Construye clases que colaboren entre sí. Practica encapsulación, constructores, métodos de instancia y estáticos, igualdad y composición. Consulta la [lección 04](https://codelearnacademy.github.io/java/leccion04/). No se exige herencia.

## Itinerario

Estudia primero la misión 0, completamente resuelta. Después avanza por misiones, retos y desafíos. Cada ejercicio tiene un paquete propio y no puede importar clases de otro ejercicio.

| Nº | Enunciado | Dificultad | Tiempo | Puntos |
|---|---|---:|---:|---:|
| 0 | [Mision0: Mando de videojuegos](#mision0) | 0/5 | 25 min | 0.00 |
| 1 | [Mision1: Garaje de competición](#mision1) | 1/5 | 25 min | 0.50 |
| 2 | [Mision2: Guerrero equipado](#mision2) | 1/5 | 25 min | 0.50 |
| 3 | [Mision3: Robot explorador](#mision3) | 2/5 | 30 min | 0.75 |
| 4 | [Mision4: Cofre del tesoro](#mision4) | 2/5 | 30 min | 0.75 |
| 5 | [Reto5: Tienda del mercader](#reto5) | 3/5 | 40 min | 1.00 |
| 6 | [Reto6: Nave de combate](#reto6) | 3/5 | 45 min | 1.00 |
| 7 | [Reto7: Inventario del aventurero](#reto7) | 4/5 | 50 min | 1.25 |
| 8 | [Desafio8: Equipo de competición](#desafio8) | 4/5 | 45 min | 1.25 |
| 9 | [Desafio9: Torneo arcade](#desafio9) | 4/5 | 55 min | 1.25 |
| 10 | [Desafio10: Estación espacial](#desafio10) | 5/5 | 75 min | 1.75 |

Tiempo estimado: 7 horas y 25 minutos, incluido el tutorial (orientativo).

## Normas comunes

- JDK 21, Maven 3.9+, Python 3.9+. Ejecuta desde esta carpeta.
- Usa nombres descriptivos en lowerCamelCase para atributos, parámetros y variables locales (por ejemplo, `pila`, `mando`, `velocidadMaxima` y `jugador1`). Evita abreviaturas de una sola letra. Las clases usan PascalCase y las constantes usan MAYUSCULAS_CON_GUIONES_BAJOS.
- Atributos privados; `identificador` de tipo `String` y `final`; referencias a componentes y arrays finales. Propiedades fijas como `capacidad`, `velocidadMaxima`, `danio`, `precio` y `codigo` también son `final`.
- Los textos obligatorios nulos o blancos y argumentos numéricos inválidos lanzan IllegalArgumentException. Los componentes, arrays y objetos requeridos nulos lanzan NullPointerException.
- Los componentes se conservan por referencia (no se copian); los arrays se copian superficialmente en constructor y getter. No se comparten componentes entre propietarios en los ejemplos. En UML estricto, una referencia compartida puede representar agregación.
- Usa arrays de longitud 3, no colecciones. Los huecos son null. No dupliques estados de componentes.
- Los getters booleanos de esta API se llaman `getAbierta()` y `getEncendido()`. Respeta las firmas.
- Los ejercicios 1–4 incluyen atributos y firmas; los demás incluyen firmas compilables, pero debes diseñar los atributos. Los TODO lanzan UnsupportedOperationException hasta que los implementes.
- Documenta clases, constructores, métodos públicos y constantes públicas; usa @author, @version, @param, @return y @throws cuando corresponda.
- La lógica de negocio vive en los modelos, no en la clase principal.

## Identificadores únicos (UID y UUID)

Un UID es un identificador único. En esta tarea utilizaremos UUID (Universally Unique Identifier), que Java permite generar mediante la clase `java.util.UUID`. Un UUID aleatorio tiene 128 bits y una probabilidad de colisión extremadamente pequeña; no es una garantía matemática de unicidad.

### Generar un identificador en Java

```java
import java.util.UUID;

// Dentro de un método:
String identificador = UUID.randomUUID().toString();
System.out.println(identificador);
```

Ejemplo de salida (cada ejecución genera normalmente un valor diferente):

```text
550e8400-e29b-41d4-a716-446655440000
```

`randomUUID()` es un método estático; `toString()` convierte el UUID en un `String`. No necesitas instalar ninguna dependencia adicional.

### Aplicarlo a los constructores

Observa este fragmento de `Pila.java` de la misión 0. Se muestran únicamente el atributo y los constructores que delegan; el constructor completo ya está implementado en la misión resuelta.

```java
private final String identificador;

public Pila() {
    this(java.util.UUID.randomUUID().toString());
}

public Pila(String identificador) {
    this(identificador, CAPACIDAD_DEFECTO, CAPACIDAD_DEFECTO);
}
```

También puedes importar `java.util.UUID` al principio del archivo (después de `package`) y escribir `this(UUID.randomUUID().toString());`.

El constructor completo valida que `identificador` no sea `null`, vacío ni esté formado únicamente por espacios, y lo asigna con `this.identificador = identificador;`. El atributo es `private final`: se asigna durante la construcción y no tiene setter. El getter `getIdentificador()` devuelve el valor almacenado, sin generar otro UUID.

En todas las clases de modelo de la tarea:

- El constructor sin parámetros genera un UUID nuevo para cada instancia.
- El constructor que recibe `identificador` conserva el valor proporcionado y utiliza los demás valores por defecto.
- El constructor completo conserva el `identificador` recibido y valida todos los parámetros. No exige que un identificador explícito tenga formato UUID; por ejemplo, `"pila01"` es válido.
- `equals()` compara el tipo y el `identificador`; `hashCode()` debe ser coherente con esa igualdad. Los cambios de estado no alteran la identidad.

```java
Pila primeraPila = new Pila();
Pila segundaPila = new Pila();
Pila pilaDePrueba = new Pila("pila01", 3, 3);

System.out.println(primeraPila.getIdentificador());
System.out.println(segundaPila.getIdentificador());
System.out.println(pilaDePrueba.getIdentificador()); // pila01
```

No generes un UUID en cada llamada al getter ni uses un único UUID estático compartido por todas las instancias.

## Estructura del proyecto

```text
unidad-4/tarea-4/
├── README.md
├── ENTREGA.md
├── pom.xml                 # Proyecto Maven único
├── calcularNota.py
├── evaluarJavaDoc.py
├── rubrica.json
├── javadoc-nota.json
├── assets/
│   ├── images/
│   └── uml/
└── src/
    ├── main/java/ies/puerto/es/
    └── test/java/ies/puerto/es/
```

Ejecuta Maven desde `unidad-4/tarea-4/` (la carpeta que contiene este README).

## Ejecutar

```bash
mvn compile
mvn -Dtest=Mision0Test test
java -cp target/classes ies.puerto.es.mision0.Mision0
mvn -Dtest=Mision1Test test
```

## Autocalificación

```bash
mvn clean verify -Pnota
```

El perfil `nota` ejecuta las pruebas y, en la fase `verify`, llama automáticamente a `calcularNota.py`. Los tests fallidos no interrumpen la evaluación; los errores de compilación sí. No es necesario ejecutar Python por separado. Los resultados se muestran en consola y se guardan en `correccion/nota.md` y `correccion/nota.json`. Consulta la [rúbrica de evaluación](#rubrica). Las 10 pruebas del tutorial no puntúan. Las 100 oficiales se ponderan por ejercicio. El JavaDoc tiene comprobación automática orientativa y revisión docente definitiva. No edites pruebas ni scripts. Un error de compilación afecta al proyecto común: corrígelo antes de evaluar.

Si Python se invoca como `python` en tu sistema, utiliza `mvn clean verify -Pnota -Dpython.executable=python`.

## Entrega

Sube esta carpeta a `github.com/{alumno}/dam-pro/unidad-4/tarea-4`. Completa [ENTREGA.md](ENTREGA.md) con autor, evidencias y explicación. No subas target ni informes generados salvo indicación docente.


<a name="rubrica"></a>

## Rúbrica de evaluación

| Ejercicio | Funcionamiento (80 %) | JavaDoc (20 %) | Total |
|---|---:|---:|---:|
| mision1 | 0.40 | 0.10 | 0.50 |
| mision2 | 0.40 | 0.10 | 0.50 |
| mision3 | 0.60 | 0.15 | 0.75 |
| mision4 | 0.60 | 0.15 | 0.75 |
| reto5 | 0.80 | 0.20 | 1.00 |
| reto6 | 0.80 | 0.20 | 1.00 |
| reto7 | 1.00 | 0.25 | 1.25 |
| desafio8 | 1.00 | 0.25 | 1.25 |
| desafio9 | 1.00 | 0.25 | 1.25 |
| desafio10 | 1.40 | 0.35 | 1.75 |
| Total | 8,00 | 2,00 | 10,00 |

Cada ejercicio tiene diez tests oficiales de igual valor dentro de su bloque. Evalúan estructura, constructores, validación, igualdad, estado y colaboración. Los cinco últimos tests son específicos de cada mecánica. Fallidos, omitidos y ausentes puntúan cero.

JavaDoc: cuatro criterios de igual valor dentro de su bloque: clases (descripción, autor, versión); métodos y constructores (descripción); parámetros y retornos; contratos y excepciones. El criterio se aplica a todas las clases, incluida la principal. Solo se puntúa JavaDoc si se superan al menos 8/10 tests del ejercicio. El análisis automático es orientativo: el docente puede marcar OK o NO en javadoc-nota.json, y PENDIENTE mantiene la nota provisional.

Nota = suma de peso × 0,8 × tests correctos/10 + peso × 0,2 × criterios válidos/4 (si ≥8 tests). Redondeo final a dos decimales.

La clase principal se comprueba estructuralmente; su demostración y la calidad semántica del JavaDoc se revisan manualmente, sin puntos adicionales.

---

## Enunciados completos

---

<a name="mision0"></a>

### Mision0 · Mando de videojuegos

**Dificultad:** 0/5 · **Tiempo orientativo:** 25 min · **Puntos:** 0.00 (ejemplo resuelto, no evaluable)

![Mando de videojuegos](assets/images/mision0.svg)

#### ¿Qué muestra la imagen?

Cada pulsación consume una unidad de la pila. El mando delega y no duplica energía.

#### Te ayudo a comprenderlo

El objeto `Mando` coordina la acción **Pulsar** utilizando `Pila`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Energía 3 → 2.

![Modelo de clases](assets/uml/mision0.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.mision0`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Pila

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `capacidad` | `10` |
| `int` | `energia` | `10` |

```java
public Pila()
public Pila(String identificador)
public Pila(String identificador, int capacidad, int energia)
```

El atributo `capacidad` debe ser positivo. El atributo `energia` debe estar entre `0` y `capacidad`, ambos incluidos.

Getters públicos: `getIdentificador()`, `getCapacidad()`, `getEnergia()`.

- `boolean consumir(int cantidad)`: El parámetro `cantidad` debe ser positivo; si no alcanza devuelve `false` sin cambios.
- `void recargar(int cantidad)`: El parámetro `cantidad` debe ser positivo; limita a la capacidad.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Mando

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `modelo` | `"Arcade"` |
| `Pila` | `pila` | `new Pila()` |

```java
public Mando()
public Mando(String identificador)
public Mando(String identificador, String modelo, Pila pila)
```

Getters públicos: `getIdentificador()`, `getModelo()`, `getPila()`.

- `void setModelo(String modelo)`: Valida texto no nulo ni blanco.
- `boolean pulsarBoton()`: Consume una unidad mediante la pila.
- `void recargar(int cantidad)`: Delega en la pila.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Pila pila = new Pila("pila01", 3, 3);
Mando mando = new Mando("mando01", "Arcade", pila);
System.out.println(mando.pulsarBoton());
System.out.println(pila.getEnergia());
```

Salida esperada:

```text
true
2
```

#### Explicación del código resuelto

- `Pila.CAPACIDAD_DEFECTO` es una constante de clase, compartida por todas las instancias.
- `this(...)` encadena los constructores; el completo valida antes de asignar.
- `Mando` contiene `private final Pila pila`; final impide sustituir la referencia, no impide modificar la energía de la pila.
- `pulsarBoton()` llama a `pila.consumir(1)`. Si no hay energía, el resultado es false y el estado no cambia.
- `equals` compara el identificador y el tipo, no el estado mutable; `hashCode` usa el mismo identificador.
- `assertSame` comprueba identidad de referencia; `assertEquals` comprueba igualdad.

Abre los tres archivos de la misión 0 y sigue los pasos con el depurador. Prueba cuatro pulsaciones con una pila de tres unidades: true, true, true, false.

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Mision0Test test
```

La solución está en `src/main/java/ies/puerto/es/mision0/`. Observa `Mando.pulsarBoton()` y `Pila.consumir()`: el primero delega y el segundo modifica el estado. `assertSame` verifica la referencia compartida. Los tests del ejemplo no puntúan.

[Volver al itinerario](#itinerario)

---

<a name="mision1"></a>

### Mision1 · Garaje de competición

**Dificultad:** 1/5 · **Tiempo orientativo:** 25 min · **Puntos:** 0.50

![Garaje de competición](assets/images/mision1.svg)

#### ¿Qué muestra la imagen?

El kart usa su motor para acelerar y frenar; la velocidad pertenece únicamente al motor.

#### Te ayudo a comprenderlo

El objeto `Kart` coordina la acción **Acelerar** utilizando `Motor`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Velocidad 0 → 80.

![Modelo de clases](assets/uml/mision1.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.mision1`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Motor

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `velocidadMaxima` | `80` |
| `int` | `velocidad` | `0` |

```java
public Motor()
public Motor(String identificador)
public Motor(String identificador, int velocidadMaxima, int velocidad)
```

El atributo `velocidadMaxima` debe ser mayor que `0`. El atributo `velocidad` debe estar entre `0` y `velocidadMaxima`, ambos incluidos.

Getters públicos: `getIdentificador()`, `getVelocidadMaxima()`, `getVelocidad()`.

- `void acelerar(int cantidad)`: El parámetro `cantidad` debe ser positivo; limita al máximo.
- `void frenar(int cantidad)`: El parámetro `cantidad` debe ser positivo; limita a cero.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Kart

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Kart básico"` |
| `Motor` | `motor` | `new Motor()` |

```java
public Kart()
public Kart(String identificador)
public Kart(String identificador, String nombre, Motor motor)
```

Getters públicos: `getIdentificador()`, `getNombre()`, `getMotor()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.
- `void acelerar(int cantidad)`: Delega la operación en el objeto `motor`.
- `void frenar(int cantidad)`: Delega la operación en el objeto `motor`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Motor motor = new Motor("motor01", 80, 0);
Kart kart = new Kart("kart01", "Rayo", motor);
kart.acelerar(90);
System.out.println(motor.getVelocidad());
kart.frenar(20);
System.out.println(motor.getVelocidad());
```

Salida esperada:

```text
80
60
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Mision1Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="mision2"></a>

### Mision2 · Guerrero equipado

**Dificultad:** 1/5 · **Tiempo orientativo:** 25 min · **Puntos:** 0.50

![Guerrero equipado](assets/images/mision2.svg)

#### ¿Qué muestra la imagen?

Cada ataque reduce la durabilidad del arma; un arma agotada no provoca daño.

#### Te ayudo a comprenderlo

El objeto `Guerrero` coordina la acción **Atacar** utilizando `Arma`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Durabilidad 1 → 0.

![Modelo de clases](assets/uml/mision2.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.mision2`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Arma

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `danio` | `20` |
| `int` | `durabilidad` | `3` |

```java
public Arma()
public Arma(String identificador)
public Arma(String identificador, int danio, int durabilidad)
```

El atributo `danio` debe ser positivo y `durabilidad` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getDanio()`, `getDurabilidad()`.

- `int atacar()`: Consume una unidad de durabilidad y devuelve `danio`, o 0 si agotada.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Guerrero

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Guerrero"` |
| `Arma` | `arma` | `new Arma()` |

```java
public Guerrero()
public Guerrero(String identificador)
public Guerrero(String identificador, String nombre, Arma arma)
```

Getters públicos: `getIdentificador()`, `getNombre()`, `getArma()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.
- `int atacar()`: Delega la operación en el objeto `arma`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Arma arma = new Arma("arma01", 20, 1);
Guerrero guerrero = new Guerrero("guerrero01", "Luz", arma);
System.out.println(guerrero.atacar());
System.out.println(guerrero.atacar());
```

Salida esperada:

```text
20
0
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Mision2Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="mision3"></a>

### Mision3 · Robot explorador

**Dificultad:** 2/5 · **Tiempo orientativo:** 30 min · **Puntos:** 0.75

![Robot explorador](assets/images/mision3.svg)

#### ¿Qué muestra la imagen?

El robot avanza un sector solo si su batería puede entregar una unidad de energía.

#### Te ayudo a comprenderlo

El objeto `Robot` coordina la acción **Mover** utilizando `Bateria`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Sector 0 → 1.

![Modelo de clases](assets/uml/mision3.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.mision3`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Bateria

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `capacidad` | `10` |
| `int` | `energia` | `10` |

```java
public Bateria()
public Bateria(String identificador)
public Bateria(String identificador, int capacidad, int energia)
```

El atributo `capacidad` debe ser positivo. El atributo `energia` debe estar entre `0` y `capacidad`, ambos incluidos.

Getters públicos: `getIdentificador()`, `getCapacidad()`, `getEnergia()`.

- `boolean consumir(int cantidad)`: El parámetro `cantidad` debe ser positivo; si no alcanza devuelve `false` sin cambios.
- `void recargar(int cantidad)`: El parámetro `cantidad` debe ser positivo; limita a la capacidad.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Robot

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Robot"` |
| `int` | `sector` | `0` |
| `Bateria` | `bateria` | `new Bateria()` |

```java
public Robot()
public Robot(String identificador)
public Robot(String identificador, String nombre, int sector, Bateria bateria)
```

El atributo `sector` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getNombre()`, `getSector()`, `getBateria()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.
- `boolean mover()`: Si el sector es `Integer.MAX_VALUE` o no hay energía devuelve `false` sin cambios; en otro caso consume 1 y avanza.
- `void recargar(int cantidad)`: Delega la operación en el objeto `bateria`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Bateria bateria = new Bateria("bateria01", 2, 2);
Robot robot = new Robot("robot01", "Explorador", 0, bateria);
System.out.println(robot.mover());
System.out.println(robot.getSector());
System.out.println(bateria.getEnergia());
```

Salida esperada:

```text
true
1
1
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Mision3Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="mision4"></a>

### Mision4 · Cofre del tesoro

**Dificultad:** 2/5 · **Tiempo orientativo:** 30 min · **Puntos:** 0.75

![Cofre del tesoro](assets/images/mision4.svg)

#### ¿Qué muestra la imagen?

La cerradura controla la apertura; el cofre entrega su tesoro una sola vez cuando está abierto.

#### Te ayudo a comprenderlo

El objeto `Cofre` coordina la acción **Abrir** utilizando `Cerradura`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Tesoro 50 → 0.

![Modelo de clases](assets/uml/mision4.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.mision4`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Cerradura

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `codigo` | `"0000"` |
| `boolean` | `abierta` | `false` |

```java
public Cerradura()
public Cerradura(String identificador)
public Cerradura(String identificador, String codigo, boolean abierta)
```

El atributo `codigo` debe contener exactamente cuatro dígitos ASCII (`0` a `9`).

Getters públicos: `getIdentificador()`, `getCodigo()`, `getAbierta()`.

- `boolean intentarAbrir(String intento)`: Devuelve `true` y abre si coincide; intento incorrecto conserva el estado (incluido `null`).
- `void cerrar()`: Cierra la cerradura.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Cofre

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Cerradura` | `cerradura` | `new Cerradura()` |
| `int` | `tesoro` | `50` |

```java
public Cofre()
public Cofre(String identificador)
public Cofre(String identificador, Cerradura cerradura, int tesoro)
```

El atributo `tesoro` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getCerradura()`, `getTesoro()`.

- `boolean abrir(String intento)`: Delega la operación en el objeto `cerradura`.
- `int recoger()`: Si está abierto entrega todo el tesoro y lo pone a cero; cerrado devuelve 0.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Cofre cofre = new Cofre();
System.out.println(cofre.recoger());
cofre.abrir("0000");
System.out.println(cofre.recoger());
System.out.println(cofre.recoger());
```

Salida esperada:

```text
0
50
0
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Mision4Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="reto5"></a>

### Reto5 · Tienda del mercader

**Dificultad:** 3/5 · **Tiempo orientativo:** 40 min · **Puntos:** 1.00

![Tienda del mercader](assets/images/reto5.svg)

#### ¿Qué muestra la imagen?

Un jugador compra productos con su monedero; la compra no modifica el saldo si es insuficiente.

#### Te ayudo a comprenderlo

El objeto `Jugador` coordina la acción **Comprar** utilizando `Monedero + Producto`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Saldo 100 → 70.

![Modelo de clases](assets/uml/reto5.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.reto5`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Producto

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Poción"` |
| `int` | `precio` | `30` |

```java
public Producto()
public Producto(String identificador)
public Producto(String identificador, String nombre, int precio)
```

El atributo `precio` debe ser mayor que `0`.

Getters públicos: `getIdentificador()`, `getNombre()`, `getPrecio()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Monedero

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `saldo` | `100` |

```java
public Monedero()
public Monedero(String identificador)
public Monedero(String identificador, int saldo)
```

El atributo `saldo` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getSaldo()`.

- `boolean gastar(int cantidad)`: El parámetro `cantidad` debe ser positivo; `false` sin cambios si no alcanza.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Jugador

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Jugador"` |
| `Monedero` | `monedero` | `new Monedero()` |

```java
public Jugador()
public Jugador(String identificador)
public Jugador(String identificador, String nombre, Monedero monedero)
```

Getters públicos: `getIdentificador()`, `getNombre()`, `getMonedero()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.
- `boolean comprar(Producto producto)`: Rechaza `null`; delega el gasto del precio.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Jugador jugador = new Jugador();
System.out.println(jugador.comprar(new Producto()));
System.out.println(jugador.getMonedero().getSaldo());
```

Salida esperada:

```text
true
70
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Reto5Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="reto6"></a>

### Reto6 · Nave de combate

**Dificultad:** 3/5 · **Tiempo orientativo:** 45 min · **Puntos:** 1.00

![Nave de combate](assets/images/reto6.svg)

#### ¿Qué muestra la imagen?

El escudo absorbe daño antes de la vida; el arma consume munición al disparar.

#### Te ayudo a comprenderlo

El objeto `Nave` coordina la acción **Impacto 70** utilizando `Arma + Escudo`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Vida 100 → 80.

![Modelo de clases](assets/uml/reto6.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.reto6`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Arma

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `danio` | `20` |
| `int` | `municion` | `5` |

```java
public Arma()
public Arma(String identificador)
public Arma(String identificador, int danio, int municion)
```

El atributo `danio` debe ser positivo y `municion` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getDanio()`, `getMunicion()`.

- `int disparar()`: Si queda munición consume una unidad y devuelve `danio`; si no, devuelve 0.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Escudo

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `resistencia` | `50` |

```java
public Escudo()
public Escudo(String identificador)
public Escudo(String identificador, int resistencia)
```

El atributo `resistencia` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getResistencia()`.

- `int absorber(int impacto)`: Impacto positivo; devuelve daño sobrante.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Nave

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `vida` | `100` |
| `Arma` | `arma` | `new Arma()` |
| `Escudo` | `escudo` | `new Escudo()` |

```java
public Nave()
public Nave(String identificador)
public Nave(String identificador, int vida, Arma arma, Escudo escudo)
```

El atributo `vida` debe estar entre `0` y `100`, ambos incluidos. Una nave destruida (`vida == 0`) no cambia de estado al recibir impactos.

Getters públicos: `getIdentificador()`, `getVida()`, `getArma()`, `getEscudo()`.

- `int disparar()`: Devuelve 0 si vida es 0; si no, delega en arma.
- `void recibirImpacto(int impacto)`: Impacto positivo; escudo absorbe primero; vida nunca negativa.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Nave nave = new Nave();
nave.recibirImpacto(70);
System.out.println(nave.getVida());
System.out.println(nave.disparar());
```

Salida esperada:

```text
80
20
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Reto6Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="reto7"></a>

### Reto7 · Inventario del aventurero

**Dificultad:** 4/5 · **Tiempo orientativo:** 50 min · **Puntos:** 1.25

![Inventario del aventurero](assets/images/reto7.svg)

#### ¿Qué muestra la imagen?

El aventurero guarda objetos en un inventario de tres huecos. Busca, elimina y evita duplicados.

#### Te ayudo a comprenderlo

El objeto `Aventurero` coordina la acción **Recoger** utilizando `Inventario → Objeto[]`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Huecos 0/3 → 1/3.

![Modelo de clases](assets/uml/reto7.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.reto7`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Objeto

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `String` | `nombre` | `"Gema"` |

```java
public Objeto()
public Objeto(String identificador)
public Objeto(String identificador, String nombre)
```

Getters públicos: `getIdentificador()`, `getNombre()`.

- `void setNombre(String nombre)`: Valida texto no nulo ni blanco.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Inventario

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Objeto[]` | `elementos` | `new Objeto[3]` |

```java
public Inventario()
public Inventario(String identificador)
public Inventario(String identificador, Objeto[] elementos)
```

El atributo `elementos` es un array de longitud `3`. Admite posiciones `null`, pero no objetos con el mismo `identificador`. Realiza una copia superficial en el constructor y en `getElementos()`.

Getters públicos: `getIdentificador()`, `getElementos()`.

- `boolean agregar(Objeto objeto)`: Rechaza `null`; devuelve `false` si `identificador` duplicado o lleno; ocupa el primer hueco.
- `Objeto buscar(String identificador)`: Devuelve el objeto con ese `identificador` o `null`; `identificador` no vacío.
- `boolean eliminar(String identificador)`: Elimina por `identificador` dejando hueco; `false` si no existe.
- `int contar()`: Número de posiciones ocupadas.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Aventurero

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Inventario` | `inventario` | `new Inventario()` |

```java
public Aventurero()
public Aventurero(String identificador)
public Aventurero(String identificador, Inventario inventario)
```

Getters públicos: `getIdentificador()`, `getInventario()`.

- `boolean recoger(Objeto objeto)`: Delega la operación en el objeto `inventario`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Aventurero aventurero = new Aventurero();
aventurero.recoger(new Objeto("gema01"));
System.out.println(aventurero.getInventario().contar());
System.out.println(aventurero.recoger(new Objeto("gema01")));
```

Salida esperada:

```text
1
false
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Reto7Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="desafio8"></a>

### Desafio8 · Equipo de competición

**Dificultad:** 4/5 · **Tiempo orientativo:** 45 min · **Puntos:** 1.25

![Equipo de competición](assets/images/desafio8.svg)

#### ¿Qué muestra la imagen?

El equipo reúne hasta tres jugadores, suma sus puntos y localiza al mejor.

#### Te ayudo a comprenderlo

El objeto `Equipo` coordina la acción **Sumar** utilizando `Jugador[]`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: 15 + 25 = 40.

![Modelo de clases](assets/uml/desafio8.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.desafio8`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Jugador

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `puntos` | `0` |

```java
public Jugador()
public Jugador(String identificador)
public Jugador(String identificador, int puntos)
```

El atributo `puntos` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getPuntos()`.

- `void sumar(int cantidad)`: El parámetro `cantidad` debe ser positivo; suma sin desbordamiento (satura en `Integer.MAX_VALUE`).

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Equipo

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Jugador[]` | `elementos` | `new Jugador[3]` |

```java
public Equipo()
public Equipo(String identificador)
public Equipo(String identificador, Jugador[] elementos)
```

El atributo `elementos` es un array de longitud `3`. Admite posiciones `null`, pero no objetos con el mismo `identificador`. Realiza una copia superficial en el constructor y en `getElementos()`.

Getters públicos: `getIdentificador()`, `getElementos()`.

- `boolean agregar(Jugador objeto)`: Rechaza `null`; devuelve `false` si `identificador` duplicado o lleno; ocupa el primer hueco.
- `Jugador buscar(String identificador)`: Devuelve el objeto con ese `identificador` o `null`; `identificador` no vacío.
- `boolean eliminar(String identificador)`: Elimina por `identificador` dejando hueco; `false` si no existe.
- `int contar()`: Número de posiciones ocupadas.
- `long totalPuntos()`: Suma los puntos de los jugadores presentes.
- `Jugador mejorJugador()`: Mayor puntuación; empate: primer hueco ocupado; vacío: `null`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Equipo equipo = new Equipo();
equipo.agregar(new Jugador("jugador01", 15));
equipo.agregar(new Jugador("jugador02", 25));
System.out.println(equipo.totalPuntos());
System.out.println(equipo.mejorJugador().getIdentificador());
```

Salida esperada:

```text
40
jugador02
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Desafio8Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="desafio9"></a>

### Desafio9 · Torneo arcade

**Dificultad:** 4/5 · **Tiempo orientativo:** 55 min · **Puntos:** 1.25

![Torneo arcade](assets/images/desafio9.svg)

#### ¿Qué muestra la imagen?

Cada partida posee un marcador. El torneo calcula total, máximo y media de hasta tres partidas.

#### Te ayudo a comprenderlo

El objeto `Torneo` coordina la acción **Calcular** utilizando `Partida[] → Marcador`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: 100 + 250 = 350.

![Modelo de clases](assets/uml/desafio9.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.desafio9`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Marcador

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `puntos` | `0` |

```java
public Marcador()
public Marcador(String identificador)
public Marcador(String identificador, int puntos)
```

El atributo `puntos` debe ser mayor o igual que `0`.

Getters públicos: `getIdentificador()`, `getPuntos()`.

- `void sumar(int cantidad)`: El parámetro `cantidad` debe ser positivo; satura en `Integer.MAX_VALUE`.
- `static String formatear(int puntos)`: Puntos no negativos; mínimo seis dígitos, sin truncar.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Partida

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Marcador` | `marcador` | `new Marcador()` |

```java
public Partida()
public Partida(String identificador)
public Partida(String identificador, Marcador marcador)
```

Getters públicos: `getIdentificador()`, `getMarcador()`.

- `void sumar(int cantidad)`: Delega la operación en el objeto `marcador`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Torneo

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Partida[]` | `elementos` | `new Partida[3]` |

```java
public Torneo()
public Torneo(String identificador)
public Torneo(String identificador, Partida[] elementos)
```

El atributo `elementos` es un array de longitud `3`. Admite posiciones `null`, pero no objetos con el mismo `identificador`. Realiza una copia superficial en el constructor y en `getElementos()`.

Getters públicos: `getIdentificador()`, `getElementos()`.

- `boolean agregar(Partida objeto)`: Rechaza `null`; devuelve `false` si `identificador` duplicado o lleno; ocupa el primer hueco.
- `Partida buscar(String identificador)`: Devuelve el objeto con ese `identificador` o `null`; `identificador` no vacío.
- `boolean eliminar(String identificador)`: Elimina por `identificador` dejando hueco; `false` si no existe.
- `int contar()`: Número de posiciones ocupadas.
- `long totalPuntos()`: Suma de marcadores presentes.
- `int maximo()`: Mayor puntuación; 0 si vacío.
- `double media()`: Media de partidas presentes; 0 si vacío.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
Torneo torneo = new Torneo();
torneo.agregar(new Partida("partida01", new Marcador("marcador01", 100)));
torneo.agregar(new Partida("partida02", new Marcador("marcador02", 250)));
System.out.println(torneo.maximo());
System.out.println(torneo.media());
```

Salida esperada:

```text
250
175.0
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Desafio9Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

---

<a name="desafio10"></a>

### Desafio10 · Estación espacial

**Dificultad:** 5/5 · **Tiempo orientativo:** 75 min · **Puntos:** 1.75

![Estación espacial](assets/images/desafio10.svg)

#### ¿Qué muestra la imagen?

La estación aloja naves. Despegar exige motor apagado y combustible suficiente; repostar solo con motor apagado.

#### Te ayudo a comprenderlo

El objeto `EstacionEspacial` coordina la acción **Despegar** utilizando `Nave[] → Motor + Deposito`. El estado se guarda en la clase responsable, no se duplica. Ejemplo: Combustible 10 → 7.

![Modelo de clases](assets/uml/desafio10.svg)

#### Contrato de clases

Paquete: `ies.puerto.es.desafio10`. Cada clase de modelo tiene un `identificador` privado, final, no nulo ni blanco. Los tres constructores son públicos. El constructor sin parámetros genera un UUID nuevo con `UUID.randomUUID().toString()`; el constructor que recibe `identificador` usa los demás valores por defecto. El completo recibe los atributos en el orden indicado. Usa `this(...)` para encadenarlos.

##### Motor

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `boolean` | `encendido` | `false` |

```java
public Motor()
public Motor(String identificador)
public Motor(String identificador, boolean encendido)
```

Getters públicos: `getIdentificador()`, `getEncendido()`.

- `void encender()`: Enciende el motor.
- `void apagar()`: Apaga el motor.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Deposito

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `int` | `capacidad` | `10` |
| `int` | `combustible` | `10` |

```java
public Deposito()
public Deposito(String identificador)
public Deposito(String identificador, int capacidad, int combustible)
```

El atributo `capacidad` debe ser positivo. El atributo `combustible` debe estar entre `0` y `capacidad`, ambos incluidos.

Getters públicos: `getIdentificador()`, `getCapacidad()`, `getCombustible()`.

- `boolean consumir(int cantidad)`: El parámetro `cantidad` debe ser positivo; si no alcanza devuelve `false` sin cambios.
- `void recargar(int cantidad)`: El parámetro `cantidad` debe ser positivo; limita a la capacidad.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### Nave

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Motor` | `motor` | `new Motor()` |
| `Deposito` | `deposito` | `new Deposito()` |

```java
public Nave()
public Nave(String identificador)
public Nave(String identificador, Motor motor, Deposito deposito)
```

Getters públicos: `getIdentificador()`, `getMotor()`, `getDeposito()`.

- `boolean despegar()`: Si motor encendido o combustible insuficiente devuelve `false` sin cambios; si no, consume 3 y enciende.
- `void aterrizar()`: Apaga motor.
- `boolean repostar(int cantidad)`: El parámetro `cantidad` debe ser positivo; `false` si motor encendido; si no, recarga y devuelve `true`.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

##### EstacionEspacial

| Tipo | Atributo | Valor por defecto |
|---|---|---|
| `String` | `identificador` | `UUID.randomUUID().toString()` |
| `Nave[]` | `elementos` | `new Nave[3]` |

```java
public EstacionEspacial()
public EstacionEspacial(String identificador)
public EstacionEspacial(String identificador, Nave[] elementos)
```

El atributo `elementos` es un array de longitud `3`. Admite posiciones `null`, pero no objetos con el mismo `identificador`. Realiza una copia superficial en el constructor y en `getElementos()`.

Getters públicos: `getIdentificador()`, `getElementos()`.

- `boolean agregar(Nave objeto)`: Rechaza `null`; devuelve `false` si `identificador` duplicado o lleno; ocupa el primer hueco.
- `Nave buscar(String identificador)`: Devuelve el objeto con ese `identificador` o `null`; `identificador` no vacío.
- `boolean eliminar(String identificador)`: Elimina por `identificador` dejando hueco; `false` si no existe.
- `int contar()`: Número de posiciones ocupadas.
- `boolean autorizarDespegue(String identificador)`: Busca nave; `false` si no existe; delega despegue.
- `boolean repostar(String identificador, int cantidad)`: Cantidad positiva incluso si no existe; busca y delega; `false` si no existe.

Implementa `equals(Object)` y `hashCode()` de forma coherente con el tipo y el atributo `identificador`. Implementa `toString()` incluyendo todos los atributos.

#### Ejemplo de utilización

```java
EstacionEspacial estacionEspacial = new EstacionEspacial();
Nave nave = new Nave("nave01");
estacionEspacial.agregar(nave);
System.out.println(estacionEspacial.autorizarDespegue("nave01"));
System.out.println(nave.getDeposito().getCombustible());
System.out.println(estacionEspacial.repostar("nave01", 3));
```

Salida esperada:

```text
true
7
false
```

#### Pasos de trabajo

1. Lee los contratos y localiza las clases.
2. Implementa atributos y constructores; valida antes de cambiar estado.
3. Implementa getters, operaciones y delegación.
4. Completa igualdad, representación textual y JavaDoc.
5. En la clase principal, reproduce el ejemplo y añade un caso límite o rechazo; imprime el estado final.
6. Ejecuta las pruebas desde la raíz:

```bash
mvn -Dtest=Desafio10Test test
```

No cambies los tests. Cada prueba superada aporta una décima parte del 80 % del peso del ejercicio. El JavaDoc aporta el 20 % restante según la rúbrica.

[Volver al itinerario](#itinerario)

# GAME DEV — Aprende Java creando un videojuego

## Guía de trabajo

**Entrega:** el proyecto Maven completo con los veinte archivos Java terminados. Trabaja con JDK 11 o superior y Maven 3.6.3 o superior. No se incluyen soluciones completas.

Trabaja una misión cada vez. Lee el objetivo, abre los archivos preparados, programa un paso y comprueba el resultado. Completa cada paso antes de continuar. Si necesitas ayuda, consulta las pistas o pregunta al docente. No necesitas Scanner, arrays ni herencia. Los paquetes ya están preparados: conserva la primera línea `package` de cada archivo.

## Antes de empezar: abre el proyecto Maven

1. Descomprime el ZIP en una carpeta de trabajo.
2. Abre la carpeta `GameDev_Maven` (la que contiene `pom.xml`) en tu IDE. En IntelliJ IDEA, selecciona **Open**; en Eclipse, **Import > Existing Maven Projects**; en VS Code, abre la carpeta con las extensiones de Java instaladas.
3. Selecciona un JDK 11 o superior y espera a que Maven termine de importar el proyecto. La primera vez puede necesitar conexión a Internet.
4. Abre `src/main/java/mision01/Ejercicio1.java` y ejecuta su método `main`. Debe aparecer `Misión 01: proyecto preparado`.
5. Abre `Personaje.java` y empieza la misión 1. Los comentarios TODO indican dónde escribir tu código. No borres la declaración `package`.

### Estructura del proyecto

```text
GameDev_Maven/
├── pom.xml
├── README.md
├── imagenes/                 (10 ilustraciones)
└── src/main/java/
    ├── mision01/
    │   ├── Personaje.java
    │   └── Ejercicio1.java
    ├── mision02/
    │   ├── Espada.java
    │   └── Ejercicio2.java
    ├── mision03/
    │   ├── Jugador.java
    │   └── Ejercicio3.java
    ├── mision04/
    │   ├── Monedero.java
    │   └── Ejercicio4.java
    ├── mision05/
    │   ├── PerfilJugador.java
    │   └── Ejercicio5.java
    ├── mision06/
    │   ├── Pocion.java
    │   └── Ejercicio6.java
    ├── mision07/
    │   ├── Armadura.java
    │   └── Ejercicio7.java
    ├── mision08/
    │   ├── Cofre.java
    │   └── Ejercicio8.java
    ├── mision09/
    │   ├── Montura.java
    │   └── Ejercicio9.java
    └── mision10/
        ├── Mision.java
        └── Ejercicio10.java
```

### Compilar y ejecutar desde la terminal

Abre la terminal en la raíz del proyecto (donde está `pom.xml`).

```bash
mvn compile
java -cp target/classes mision01.Ejercicio1
```

Para otra misión, cambia el paquete y la clase, por ejemplo `java -cp target/classes mision02.Ejercicio2`. Vuelve a ejecutar `mvn compile` después de modificar el código. Maven compila todos los paquetes: si otro ejercicio contiene errores, corrígelos antes de continuar. También puedes ejecutar cada clase desde el IDE.

No necesitas modificar `pom.xml`: JUnit 5 ya está configurado para las pruebas. Cada misión es independiente en su lógica, aunque todas pertenecen al mismo proyecto Maven.

## Verifica tus misiones con JUnit 5

Las pruebas están en `src/test/java/mision01` a `mision10`, con una clase de test por misión. No debes modificar los tests ni la utilidad `apoyo/Verificacion.java`. Esta utiliza reflexión internamente para que las clases vacías puedan compilar y las pruebas indiquen qué falta; no necesitas aprender reflexión.

1. Abre la terminal en la raíz del proyecto.
2. Ejecuta `mvn -Dtest=PersonajeTest test` para comprobar la primera misión.
3. Lee el nombre y mensaje de la prueba que falla. Completa el código y vuelve a ejecutarla.
4. Cuando termines todas las misiones, ejecuta `mvn test`.

También puedes ejecutar cada clase de test desde el IDE. Al principio es normal que las pruebas fallen: las clases están incompletas. Un error de compilación en cualquier misión debe corregirse antes de ejecutar los tests. La primera ejecución necesita descargar las dependencias de Maven.

| Resultado | Significado |
|---|---|
| Tests verdes / BUILD SUCCESS | Las comprobaciones ejecutadas han pasado. |
| Failure / Error | Lee el mensaje y revisa el código indicado. |
| BUILD FAILURE por compilación | Corrige primero los errores de Java. |

Los tests comprueban el modelo, no sustituyen la ejecución de `EjercicioX` ni la revisión de Javadoc por el docente. Los retos voluntarios no son obligatorios para superar las pruebas. Los textos de `toString()` y los métodos de impresión deben seguir los ejemplos del README.

## Cómo documentar el código con Javadoc

Javadoc utiliza comentarios que empiezan por `/**` y terminan por `*/`. Se escriben inmediatamente antes del elemento documentado. Explica qué hace el código, no traduzcas cada instrucción.

| Elemento    | Qué documentar                                                              |
|-------------|-----------------------------------------------------------------------------|
| Clase       | Qué representa y cuál es su responsabilidad.                                |
| Atributo    | Qué almacena, unidades y límites si existen.                                |
| Constructor | Cómo se inicializa el objeto y sus parámetros.                              |
| Método      | Qué hace, qué modifica y qué condiciones debe cumplir.                      |
| `@author`   | Autor de la clase: sustituye Alumno por tu nombre.                          |
| `@version`  | Versión de la clase, por ejemplo 1.0.                                       |
| `@param`    | Nombre exacto y significado de cada parámetro.                              |
| `@return`   | Significado del valor devuelto; no se usa en métodos void ni constructores. |
| `@throws`   | Excepción que puede lanzar el método, si corresponde.                       |

Ejemplo:

``` java
/**
 * Representa una poción de curación.
 * @author Alumno
 * @version 1.0
 */
public class Pocion {
    /** Puntos de vida que recupera. */
    private int puntos;

    /**
     * Crea una poción con una cantidad de curación.
     * @param puntos puntos de vida que recupera
     * @throws IllegalArgumentException si los puntos no son positivos
     */
    public Pocion(int puntos) {
        if (puntos <= 0) {
            throw new IllegalArgumentException("Los puntos deben ser positivos");
        }
        this.puntos = puntos;
    }

    /**
     * Consulta la capacidad de curación.
     * @return puntos de vida que recupera
     */
    public int getPuntos() {
        return puntos;
    }
}
```

Los comentarios `//` sirven para aclarar decisiones puntuales dentro de un método. No sustituyen a Javadoc. Para generar documentación HTML, ejecuta `mvn javadoc:javadoc` desde la raíz del proyecto y abre `target/reports/apidocs/index.html` (o la ruta que indique Maven).

------------------------------------------------------------------------

## Validar los constructores

Desde la misión 2, comprueba todos los parámetros antes de asignar atributos. Si un dato es incorrecto, utiliza `throw new IllegalArgumentException("Mensaje del error");`. Esta excepción no necesita declararse con `throws` en la firma del constructor, pero sí se documenta con `@throws` en Javadoc.

Para un texto, `nombre == null || nombre.isBlank()` detecta valores nulos, vacíos o formados solo por espacios (Java 11 o posterior). El operador `||` evita evaluar `isBlank()` cuando el nombre es nulo.

En la clase `EjercicioX` correspondiente, prueba primero los datos válidos y después los incorrectos. Usa `try` y `catch` para comprobar la excepción sin detener el resto del programa. `getMessage()` muestra el mensaje del error. No captures la excepción dentro del constructor.

La misión 1 conserva el constructor implícito sin parámetros: todavía no hay parámetros que validar.

## Representar y comparar objetos

En todas las misiones añade estos tres métodos después de los métodos anteriores:

1. `toString()`: devuelve un texto con todos los atributos. No imprime por pantalla. En la clase `EjercicioX`, usa `System.out.println(objeto)` para comprobarlo.
2. `equals(Object obj)`: comprueba primero si es el mismo objeto (`this == obj`), después si es nulo o de otra clase, y finalmente compara el atributo que identifica al objeto. Utiliza `java.util.Objects.equals` para comparar textos incluso si son nulos.
3. `hashCode()`: devuelve un código calculado con el mismo atributo que usa equals. Sigue el patrón indicado por el docente; no necesitas estudiar todavía las tablas hash.

Escribe `@Override` antes de cada método para indicar que sobrescribes un método de Object. Documenta los tres con Javadoc: descripción, `@param obj` en equals y `@return` en los tres. No confundas `==` (misma referencia) con `equals` (igualdad lógica).

Para esta práctica, los nombres identifican a los personajes, espadas, jugadores y perfiles; el propietario identifica al monedero. Se supone que esos identificadores son únicos dentro del juego. No compares la vida, las monedas o la experiencia: pueden cambiar durante la partida. No cambies el identificador después de crear el objeto.

## Orden de trabajo

En cada misión, realiza un paso, guarda y comprueba antes de continuar. Utiliza los resultados esperados para comprobar tu código.

## Misión 1. Crea tu personaje

**Verificación automática:** `mvn -Dtest=PersonajeTest test`.

![Ilustración RPG: personaje](imagenes/01-personaje.png)

**Objetivo:** Crear clases, atributos y objetos.

### Enunciado

Representa dos personajes con nombre, nivel y vida. En esta primera misión se permite el acceso directo a los atributos; más adelante aprenderás a protegerlos.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision01`. Los archivos `Personaje.java` y `Ejercicio1.java` ya están creados.

| Atributo | Declaración (tipo y visibilidad) |
|----------|----------------------------------|
| `nombre` | `String`                         |
| `nivel`  | `int`                            |
| `vida`   | `int`                            |

### Pasos para resolver la misión

2. Declara `String nombre`, `int nivel` e `int vida` dentro de `Personaje`. En esta primera misión utiliza acceso por defecto (sin modificador).

3. En `Ejercicio1`, crea `Personaje personaje1 = new Personaje();`. Asigna Shadow, 1 y 100 mediante el punto.

4. Crea `personaje2` de la misma forma con Ghost, 3 y 80. Imprime los atributos de ambos. Comprueba que cambiar uno no cambia el otro.

5. No escribas un constructor todavía: Java proporciona uno sin parámetros. No hay parámetros que validar.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio1`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio1`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

``` text
Shadow | Nivel: 1 | Vida: 100
Ghost | Nivel: 3 | Vida: 80
Shadow | Nivel: 1 | Vida: 100
Misma referencia: false
Misma identidad: true
Identidad diferente: false
Comparación con null: false
Comparación con otro tipo: false
Mismo hash: true
```

### Comprueba tu trabajo

- [ ] He documentado y probado `toString()`, `equals()` y `hashCode()`.
- [ ] He comprobado igualdad, desigualdad, null y otro tipo.

- [ ] He completado los dos archivos.
- [ ] He declarado los atributos indicados.
- [ ] He completado cada paso de la misión.
- [ ] He documentado las clases y sus miembros.
- [ ] El programa compila y coincide con el resultado esperado.

**Reto voluntario:** Crea un tercer personaje y comprueba que sus datos son independientes.

------------------------------------------------------------------------


---

## Misión 2. Forja tu espada

**Verificación automática:** `mvn -Dtest=EspadaTest test`.

![Ilustración RPG: espada](imagenes/02-espada.png)

**Objetivo:** Utilizar constructores, this y métodos sin retorno.

### Enunciado

Fabrica tres espadas con diferentes materiales y daño.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision02`. Los archivos `Espada.java` y `Ejercicio2.java` ya están creados.

| Atributo   | Declaración (tipo y visibilidad) |
|------------|----------------------------------|
| `nombre`   | `String`                         |
| `material` | `String`                         |
| `danio`    | `int`                            |

### Pasos para resolver la misión

2. Declara `nombre` y `material` como `String` y `danio` como `int`.

3. Escribe `public Espada(String nombre, String material, int danio)`. Comprueba cada texto con `== null` e `isBlank()` y el daño con `<= 0`. Lanza una excepción distinta para cada error.

4. Después de validar, asigna los tres parámetros con `this`.

5. Escribe `public void mostrarInformacion()`: concatena los tres atributos y muestra el texto.

6. En `Ejercicio2`, crea las espadas básica (Madera, 10), guerrera (Hierro, 25) y legendaria (Diamante, 50). Llama al método de cada una. Prueba nombre vacío, material nulo y daño cero por separado.

7. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio2`.

8. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

9. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

10. En `Ejercicio2`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

``` text
Espada básica - Madera - 10 de daño
Espada guerrera - Hierro - 25 de daño
Espada legendaria - Diamante - 50 de daño
Excepción esperada: El nombre no puede estar vacío
Excepción esperada: El material no puede estar vacío
Excepción esperada: El daño debe ser positivo
Espada básica - Madera - 10 de daño
Misma referencia: false
Misma identidad: true
Identidad diferente: false
Comparación con null: false
Comparación con otro tipo: false
Mismo hash: true
```

### Comprueba tu trabajo

- [ ] He documentado y probado `toString()`, `equals()` y `hashCode()`.
- [ ] He comprobado igualdad, desigualdad, null y otro tipo.

- [ ] He completado los dos archivos.
- [ ] He declarado los atributos indicados.
- [ ] He completado cada paso de la misión.
- [ ] He documentado las clases y sus miembros.
- [ ] El constructor rechaza los parámetros incorrectos y documenta `@throws`.
- [ ] El programa compila y coincide con el resultado esperado.

**Reto voluntario:** Fabrica una cuarta espada con otro material.

------------------------------------------------------------------------


---

## Misión 3. Sobrevive al combate

**Verificación automática:** `mvn -Dtest=JugadorTest test`.

![Ilustración RPG: combate](imagenes/03-combate.png)

**Objetivo:** Modificar el estado de un objeto mediante métodos con parámetros.

### Enunciado

Un jugador comienza con 100 puntos de vida. Recibe daño y utiliza una poción. En esta misión solo se prueban cantidades válidas; los límites se trabajan después.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision03`. Los archivos `Jugador.java` y `Ejercicio3.java` ya están creados.

| Atributo | Declaración (tipo y visibilidad) |
|----------|----------------------------------|
| `nombre` | `String`                         |
| `vida`   | `int`                            |

### Pasos para resolver la misión

2. Declara `String nombre` e `int vida`.

3. Escribe `public Jugador(String nombre)`. Rechaza un nombre nulo o en blanco; después asigna el nombre y fija vida a 100.

4. En `public void recibirDanio(int cantidad)`, resta cantidad a vida. En `public void curar(int cantidad)`, suma cantidad a vida.

5. En `public void mostrarVida()`, imprime la vida. Esta misión solo utiliza cantidades válidas; los límites son una ampliación.

6. Crea Shadow en `Ejercicio3`. Muestra la vida, resta 30, resta 20 y suma 25, mostrando el estado después de cada acción: 100, 70, 50, 75. Prueba nombres nulo y en blanco.

7. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio3`.

8. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

9. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

10. En `Ejercicio3`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

``` text
Vida: 100
Vida: 70
Vida: 50
Vida: 75
Excepción esperada: El nombre no puede estar vacío
Excepción esperada: El nombre no puede estar vacío
Shadow | Vida: 75
Misma referencia: false
Misma identidad: true
Identidad diferente: false
Comparación con null: false
Comparación con otro tipo: false
Mismo hash: true
```

### Comprueba tu trabajo

- [ ] He documentado y probado `toString()`, `equals()` y `hashCode()`.
- [ ] He comprobado igualdad, desigualdad, null y otro tipo.

- [ ] He completado los dos archivos.
- [ ] He declarado los atributos indicados.
- [ ] He completado cada paso de la misión.
- [ ] He documentado las clases y sus miembros.
- [ ] El constructor rechaza los parámetros incorrectos y documenta `@throws`.
- [ ] El programa compila y coincide con el resultado esperado.

**Reto voluntario:** Añade validaciones para que la vida permanezca entre 0 y 100.

------------------------------------------------------------------------


---

## Misión 4. Consigue monedas

**Verificación automática:** `mvn -Dtest=MonederoTest test`.

![Ilustración RPG: monedas](imagenes/04-monedas.png)

**Objetivo:** Proteger atributos con private y validar operaciones.

### Enunciado

El jugador empieza con 100 monedas. Solo puede ganar o gastar cantidades positivas y nunca puede gastar más de su saldo.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision04`. Los archivos `Monedero.java` y `Ejercicio4.java` ya están creados.

| Atributo      | Declaración (tipo y visibilidad) |
|---------------|----------------------------------|
| `propietario` | `private String`                 |
| `monedas`     | `private int`                    |

### Pasos para resolver la misión

2. Declara `private String propietario` y `private int monedas`.

3. En `public Monedero(String propietario)`, valida el texto antes de asignarlo y fija monedas a 100.

4. En `public void ganarMonedas(int cantidad)`, si cantidad es menor o igual a cero, muestra un error y termina con `return;`. Si no, suma la cantidad.

5. En `public void gastarMonedas(int cantidad)`, rechaza cantidades no positivas o superiores a monedas; en otro caso resta la cantidad.

6. En `public int getMonedas()`, devuelve monedas. No añadas un setter.

7. En `Ejercicio4`, gana 50, gasta 80, intenta gastar 200 y ganar -50. Comprueba que quedan 70. Prueba propietario nulo y en blanco.

8. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio4`.

9. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `propietario`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

10. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

11. En `Ejercicio4`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

``` text
Inicial: 100
Tras ganar: 150
Tras comprar: 70
Compra rechazada
Cantidad no válida
Final: 70
Excepción esperada: El propietario no puede estar vacío
Excepción esperada: El propietario no puede estar vacío
Shadow | Monedas: 70
Misma referencia: false
Misma identidad: true
Identidad diferente: false
Comparación con null: false
Comparación con otro tipo: false
Mismo hash: true
```

### Comprueba tu trabajo

- [ ] He documentado y probado `toString()`, `equals()` y `hashCode()`.
- [ ] He comprobado igualdad, desigualdad, null y otro tipo.

- [ ] He completado los dos archivos.
- [ ] He declarado los atributos indicados.
- [ ] He completado cada paso de la misión.
- [ ] He documentado las clases y sus miembros.
- [ ] El constructor rechaza los parámetros incorrectos y documenta `@throws`.
- [ ] El programa compila y coincide con el resultado esperado.

**Reto voluntario:** Prueba gastar exactamente las monedas disponibles.

------------------------------------------------------------------------


---

## Misión 5. Desbloquea el siguiente nivel

**Verificación automática:** `mvn -Dtest=PerfilJugadorTest test`.

![Ilustración RPG: nivel](imagenes/05-nivel.png)

**Objetivo:** Integrar constructores, métodos, encapsulación y validación.

### Enunciado

El jugador empieza en nivel 1 con 0 XP. Cada subida cuesta 100 XP y debe solicitarse mediante un método.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision05`. Los archivos `PerfilJugador.java` y `Ejercicio5.java` ya están creados.

| Atributo      | Declaración (tipo y visibilidad) |
|---------------|----------------------------------|
| `nombre`      | `private String`                 |
| `nivel`       | `private int`                    |
| `experiencia` | `private int`                    |

### Pasos para resolver la misión

2. Declara `private String nombre`, `private int nivel` y `private int experiencia`.

3. En `public PerfilJugador(String nombre)`, valida el nombre, asigna nivel 1 y experiencia 0.

4. En `public void ganarExperiencia(int cantidad)`, rechaza cantidades no positivas; suma las demás.

5. En `public void subirNivel()`, si experiencia es menor que 100, muestra un aviso y termina. Si no, resta 100 XP y aumenta nivel en uno.

6. En `public void mostrarPerfil()`, imprime los tres atributos.

7. En `Ejercicio5`, intenta subir sin XP, gana 40 y 60, sube de nivel e intenta ganar -10. Debe terminar en nivel 2 con 0 XP. Prueba nombres inválidos.

8. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio5`.

9. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

10. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

11. En `Ejercicio5`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

``` text
Shadow | Nivel: 1 | XP: 0
No se puede subir de nivel
¡Has subido de nivel!
XP no válida
Shadow | Nivel: 2 | XP: 0
Excepción esperada: El nombre no puede estar vacío
Excepción esperada: El nombre no puede estar vacío
Shadow | Nivel: 2 | XP: 0
Misma referencia: false
Misma identidad: true
Identidad diferente: false
Comparación con null: false
Comparación con otro tipo: false
Mismo hash: true
```

### Comprueba tu trabajo

- [ ] He documentado y probado `toString()`, `equals()` y `hashCode()`.
- [ ] He comprobado igualdad, desigualdad, null y otro tipo.

- [ ] He completado los dos archivos.
- [ ] He declarado los atributos indicados.
- [ ] He completado cada paso de la misión.
- [ ] He documentado las clases y sus miembros.
- [ ] El constructor rechaza los parámetros incorrectos y documenta `@throws`.
- [ ] El programa compila y coincide con el resultado esperado.

**Reto voluntario:** Crea un método que devuelva los XP que faltan para subir de nivel.


---

## Misión 6. Fabrica pociones

**Verificación automática:** `mvn -Dtest=PocionTest test`.

![Ilustración RPG: pocion](imagenes/06-pocion.png)

### Enunciado

Una poción recupera vida y tiene un número limitado de dosis. Tu objetivo es crear la clase `Pocion` y comprobar su funcionamiento.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision06/Pocion.java` y `Ejercicio6.java` (ya creados).

| Atributo | Tipo | Regla inicial |
|---|---|---|
| `nombre` | String | No nulo ni en blanco; privado y final |
| `dosis` | int | entre 1 y 5; privado |

### Pasos para resolver la misión

2. Declara `private final String nombre` y `private int dosis`. `final` impide cambiar el identificador después del constructor.

3. En `public Pocion(String nombre, int dosis)`, valida el nombre y comprueba que dosis esté entre 1 y 5. Si falla, lanza la excepción; después asigna ambos atributos.

4. En `public int beber()`, si dosis es cero devuelve 0 inmediatamente. Si no, resta una dosis y devuelve 25.

5. En `Ejercicio6`, crea Alpha con 3 dosis. Llama cuatro veces a beber e imprime cada retorno: 25, 25, 25, 0. Comprueba que queda vacía. Prueba dosis 0 y 6 y nombre en blanco.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio6`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio6`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

```text
Alpha | dosis: 3
25
25
25
0
Alpha | dosis: 0
Misma referencia: false
Iguales: true
Distintos: false
Null: false
Otra clase: false
Mismo hash: true
Dosis no válido
Nombre no válido
```

### Comprueba tu trabajo

- [ ] He completado los dos archivos.
- [ ] El constructor rechaza valores incorrectos.
- [ ] El método respeta las reglas del juego.
- [ ] `toString()` muestra el estado.
- [ ] `equals()` y `hashCode()` son coherentes.
- [ ] He documentado el código y comprobado la salida.

**Reto voluntario:** Añade un método que indique si la poción está vacía.

---


---

## Misión 7. Equipa tu armadura

**Verificación automática:** `mvn -Dtest=ArmaduraTest test`.

![Ilustración RPG: armadura](imagenes/07-armadura.png)

### Enunciado

La armadura pierde resistencia al recibir golpes. Tu objetivo es crear la clase `Armadura` y comprobar su funcionamiento.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision07/Armadura.java` y `Ejercicio7.java` (ya creados).

| Atributo | Tipo | Regla inicial |
|---|---|---|
| `nombre` | String | No nulo ni en blanco; privado y final |
| `resistencia` | int | entre 0 y 100; privado |

### Pasos para resolver la misión

2. Declara `private final String nombre` y `private int resistencia`.

3. En `public Armadura(String nombre, int resistencia)`, valida el nombre y el rango inclusivo 0–100 antes de asignar.

4. En `public int recibirGolpe()`, resta 20 sin bajar de cero: puedes usar `Math.max(0, resistencia - 20)`. Devuelve la resistencia restante.

5. En `Ejercicio7`, crea Alpha con 80 puntos. Dos golpes devuelven 60 y 40. Como prueba adicional, aplica tres golpes más: 20, 0, 0. Prueba resistencia -1 y 101 y nombre en blanco.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio7`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio7`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

```text
Alpha | resistencia: 80
60
40
Alpha | resistencia: 40
Misma referencia: false
Iguales: true
Distintos: false
Null: false
Otra clase: false
Mismo hash: true
Resistencia no válido
Nombre no válido
```

### Comprueba tu trabajo

- [ ] He completado los dos archivos.
- [ ] El constructor rechaza valores incorrectos.
- [ ] El método respeta las reglas del juego.
- [ ] `toString()` muestra el estado.
- [ ] `equals()` y `hashCode()` son coherentes.
- [ ] He documentado el código y comprobado la salida.

**Reto voluntario:** Añade un método para reparar la armadura hasta 100.

---


---

## Misión 8. Desbloquea un cofre

**Verificación automática:** `mvn -Dtest=CofreTest test`.

![Ilustración RPG: cofre](imagenes/08-cofre.png)

### Enunciado

Un cofre guarda monedas y solo permite recogerlas una vez. Tu objetivo es crear la clase `Cofre` y comprobar su funcionamiento.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision08/Cofre.java` y `Ejercicio8.java` (ya creados).

| Atributo | Tipo | Regla inicial |
|---|---|---|
| `nombre` | String | No nulo ni en blanco; privado y final |
| `monedas` | int | mayor que 0; privado |
| `abierto` | boolean | false; privado |

### Pasos para resolver la misión

2. Declara `private final String nombre`, `private int monedas` y `private boolean abierto`.

3. En `public Cofre(String nombre, int monedas)`, valida nombre y monedas positivas. Asigna los parámetros y fija abierto a false.

4. En `public int abrir()`, si abierto es true devuelve 0. En otro caso cambia abierto a true y devuelve monedas. El atributo monedas conserva la recompensa original; abierto impide cobrarla otra vez.

5. En `Ejercicio8`, crea Alpha con 50 monedas. Abre dos veces: debe devolver 50 y 0. Prueba monedas 0 y nombre en blanco.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio8`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio8`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

```text
Alpha | monedas: 50 | abierto: false
50
0
Alpha | monedas: 50 | abierto: true
Misma referencia: false
Iguales: true
Distintos: false
Null: false
Otra clase: false
Mismo hash: true
Monedas no válido
Nombre no válido
```

### Comprueba tu trabajo

- [ ] He completado los dos archivos.
- [ ] El constructor rechaza valores incorrectos.
- [ ] El método respeta las reglas del juego.
- [ ] `toString()` muestra el estado.
- [ ] `equals()` y `hashCode()` son coherentes.
- [ ] He documentado el código y comprobado la salida.

**Reto voluntario:** Añade un método que consulte si el cofre está abierto.

---


---

## Misión 9. Consigue tu montura

**Verificación automática:** `mvn -Dtest=MonturaTest test`.

![Ilustración RPG: montura](imagenes/09-montura.png)

### Enunciado

Una montura consume energía cada vez que viaja. Tu objetivo es crear la clase `Montura` y comprobar su funcionamiento.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision09/Montura.java` y `Ejercicio9.java` (ya creados).

| Atributo | Tipo | Regla inicial |
|---|---|---|
| `nombre` | String | No nulo ni en blanco; privado y final |
| `energia` | int | entre 0 y 100; privado |

### Pasos para resolver la misión

2. Declara `private final String nombre` y `private int energia`.

3. En `public Montura(String nombre, int energia)`, valida el nombre y el rango inclusivo 0–100. Asigna los atributos después de validar.

4. En `public boolean viajar()`, si energia es menor que 30 devuelve false sin cambiarla. En otro caso resta 30 y devuelve true.

5. En `Ejercicio9`, crea Alpha con 60 de energía. Realiza tres viajes: true, true, false. Energía final: 0. Prueba energía -1 y 101 y nombre en blanco.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio9`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio9`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

```text
Alpha | energia: 60
true
true
false
Alpha | energia: 0
Misma referencia: false
Iguales: true
Distintos: false
Null: false
Otra clase: false
Mismo hash: true
Energia no válido
Nombre no válido
```

### Comprueba tu trabajo

- [ ] He completado los dos archivos.
- [ ] El constructor rechaza valores incorrectos.
- [ ] El método respeta las reglas del juego.
- [ ] `toString()` muestra el estado.
- [ ] `equals()` y `hashCode()` son coherentes.
- [ ] He documentado el código y comprobado la salida.

**Reto voluntario:** Añade un método para recuperar toda la energía.

---


---

## Misión 10. Completa una misión

**Verificación automática:** `mvn -Dtest=MisionTest test`.

![Ilustración RPG: mision](imagenes/10-mision.png)

### Enunciado

Una misión concede experiencia una sola vez. Tu objetivo es crear la clase `Mision` y comprobar su funcionamiento.

### Paso 1. Prepara los archivos

Abre `src/main/java/mision10/Mision.java` y `Ejercicio10.java` (ya creados).

| Atributo | Tipo | Regla inicial |
|---|---|---|
| `nombre` | String | No nulo ni en blanco; privado y final |
| `recompensa` | int | mayor que 0; privado |
| `completada` | boolean | false; privado |

### Pasos para resolver la misión

2. Declara `private final String nombre`, `private int recompensa` y `private boolean completada`.

3. En `public Mision(String nombre, int recompensa)`, valida el nombre y recompensa mayor que cero. Asigna los parámetros y fija completada a false.

4. En `public int completar()`, si completada es true devuelve 0. Si no, cambia completada a true y devuelve recompensa.

5. En `Ejercicio10`, crea Alpha con 100 XP de recompensa. Completa dos veces: 100 y 0. Prueba recompensa 0 y nombre en blanco.

6. Implementa `toString()` devolviendo un texto con todos los atributos. Imprime el objeto desde `Ejercicio10`.

7. Implementa `equals(Object obj)`: comprueba misma referencia, null y clase; convierte al tipo correspondiente y compara solo `nombre`. Implementa `hashCode()` con ese mismo atributo. No cambies el identificador después de crear el objeto.

8. Documenta la clase, atributos y métodos con Javadoc. Incluye `@param` para cada parámetro, `@return` para los métodos con retorno y `@throws` para el constructor si valida parámetros.

9. En `Ejercicio10`, crea dos instancias con el mismo identificador y otra distinta. Comprueba `==`, `equals`, `null`, otro tipo y los códigos hash. Compila desde la raíz con Maven y ejecuta la clase correspondiente desde el IDE o la terminal.

### Resultado esperado

```text
Alpha | recompensa: 100 | completada: false
100
0
Alpha | recompensa: 100 | completada: true
Misma referencia: false
Iguales: true
Distintos: false
Null: false
Otra clase: false
Mismo hash: true
Recompensa no válido
Nombre no válido
```

### Comprueba tu trabajo

- [ ] He completado los dos archivos.
- [ ] El constructor rechaza valores incorrectos.
- [ ] El método respeta las reglas del juego.
- [ ] `toString()` muestra el estado.
- [ ] `equals()` y `hashCode()` son coherentes.
- [ ] He documentado el código y comprobado la salida.

**Reto voluntario:** Añade un método que consulte si la misión está completada.

---

## Entrega

Entrega los archivos `.java` de las diez misiones. Sustituye Alumno por tu nombre en `@author`. Comprueba cada misión por separado. Los retos voluntarios no son obligatorios. Necesitas Java 11 o superior.

---


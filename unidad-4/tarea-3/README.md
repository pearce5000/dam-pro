# Unidad 4 · Tarea 3 · Misiones 1–10

Completa diez mecánicas de videojuegos de la [lección 04](https://codelearnacademy.github.io/java/leccion04/). Trabaja desde `unidad-4/tarea-3` con JDK 21 y Maven 3.9 o posterior. Para generar el informe de nota necesitas Python 3.9 o posterior.

## Compilar y ejecutar las pruebas

```bash
mvn compile
mvn -pl misiones -Dtest=Mision1Test test
mvn verify
```

La plantilla compila y deja marcados con `TODO` los constructores y las operaciones que debes completar. Las pruebas señalan esos métodos pendientes mientras trabajas. La tarea incluye **39 pruebas JUnit** con nombres en `camelCase`.

## Convenciones para todas las misiones

- La misión X empieza en el paquete `ies.puerto.es.misionX`. Los campos, parámetros, variables y métodos usan **camelCase**: `id`, `nombre`, `velocidad`, `velocidadMaxima` y `acelerar`. Las clases usan PascalCase.
- Mantén los campos privados. Declara `final` los identificadores, las propiedades inmutables y las referencias a colaboradores que se fijan en el constructor.
- Cada modelo tiene tres constructores públicos: vacío, con `String id` y completo. El vacío genera un identificador distinto para cada objeto, por ejemplo con `UUID.randomUUID().toString()`. El de `id` utiliza los valores de la tabla. Ambos delegan con `this(...)` hasta llegar al completo. Los constructores con menos parámetros que ya figuran en la plantilla permiten iniciar la partida con valores personalizados.
- El constructor completo recibe todos los campos de instancia. Rechaza identificadores, nombres, alias o regiones nulos o en blanco. Rechaza estados fuera de los límites con `IllegalArgumentException`. Usa también esa excepción para los argumentos inválidos en las operaciones. Una acción con argumento válido que el estado impide realizar devuelve `false` y conserva el estado.
- Implementa `equals(Object otro)`, `hashCode()` y `toString()` en todos los modelos. La igualdad compara objetos del mismo tipo. Usa `id`. Usa los mismos campos para `hashCode()`. El texto muestra la clase, el identificador y el estado con etiquetas como `velocidad=35`. En puerta y sala, muestra el identificador y el estado de apertura u ocupación.
- En cada `Main`, demuestra la mecánica, imprime los objetos y compara objetos creados con constructores diferentes. Las utilidades estáticas tienen constructor privado. Conserva los modificadores de visibilidad de la plantilla.

## Enunciados

Las firmas del constructor completo están en las clases de `src/main/java`. El estado inicial de la tabla se aplica al constructor vacío y al constructor con `id`.

| Misión | Clases y estado inicial | Mecánica y comprobación |
|---|---|---|
| 1 · Garaje | `Kart`: «Kart básico», velocidad 0, máxima 80. | `acelerar` acepta incrementos positivos y limita la velocidad a la máxima. Acelerar 90 deja el kart a 80. La máxima es positiva y la velocidad está entre 0 y la máxima. |
| 2 · Plataformas | `Avatar`: «Avatar», posición (0, 0). | `mover` suma desplazamientos enteros. `comparteCasillaCon` compara coordenadas. Dos avatares de distinto id pueden compartir casilla. |
| 3 · Cámara secreta | `PuertaSecreta`: código «0000», cerrada. | El código inicial tiene cuatro dígitos. `intentarAbrir` devuelve verdadero si el intento coincide. Un intento incorrecto conserva el estado. `cerrar` cierra la puerta. |
| 4 · Batería | `RobotExplorador`: energía 10 de 10. | Capacidad positiva y energía entre cero y la capacidad. Consumir 7 deja 3, intentar consumir 4 falla y recargar 9 deja 10. Consumo y recarga reciben cantidades positivas. |
| 5 · Contrarreloj | `CronometroCarrera`: 0 vueltas, mejor tiempo 0. | `registrarVuelta` recibe segundos positivos. Con 72, 68 y 70, quedan 3 vueltas y un mejor tiempo de 68. Cero vueltas implica mejor tiempo 0 y una o más vueltas implican mejor tiempo positivo. |
| 6 · Barra de vida | `Personaje`: «Personaje», vida 100 de 100. | Daño y curación positivos. La vida se limita entre cero y su máximo positivo. `curar` falla si el personaje está a cero. |
| 7 · Mercader | `Monedero`: saldo 0. | El saldo es no negativo. Añade o gasta cantidades positivas. Con saldo 30, gastar 25 deja 5, gastar 6 falla y gastar 5 deja 0. |
| 8 · Sala | `SalaMultijugador`: «ABC123», libre. | `esCodigoValido` comprueba seis caracteres de A–Z o 0–9 y devuelve falso para `null`. `entrar` exige código correcto y sala libre. |
| 9 · Arcade | `MarcadorArcade`: 0 puntos. | Premio estático de 10 por gema y 2 por segundo. Los valores son no negativos. Tres gemas y cinco segundos suman 40. |
| 10 · Drones | `Dron`: alias «Dron», sector 0. | Sector no negativo. Incrementa `totalCreados` una sola vez por construcción válida. Mover un dron conserva el sector de los demás. |

## Entrega

Entrega el código, los diez `Main` y las comprobaciones de las mecánicas, constructores y contratos de igualdad. Documenta el código siguiendo los cuatro criterios de la [rúbrica](RUBRICA.md). En cada misión incluye un caso correcto, un límite o rechazo y el estado después de la operación.

## Calcular la nota

```bash
mvn clean verify -Dmaven.test.failure.ignore=true
python3 calcularNota.py
```

Ejecuta ambos comandos en ese orden desde la raíz de esta tarea. El primer comando genera informes nuevos y permite que Maven continúe cuando fallan pruebas de JUnit. Si hay un error de compilación, corrígelo antes de volver a ejecutar la corrección. El segundo lee los XML de Surefire de esta tarea, las pruebas oficiales de `rubrica.json` y la revisión docente de `javadoc-nota.json`. Escribe `correccion/nota.md` y `correccion/nota.json`.

El profesorado marca cada criterio de Javadoc como `OK` o `NO` en `javadoc-nota.json`. Mientras haya criterios con `PENDIENTE`, el informe indica que la nota es provisional y asigna cero puntos a esos criterios.

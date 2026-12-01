# Campaña de entrenamiento Java

Diez misiones de preparación para el examen. Las primeras cuatro trabajan arrays, texto y fechas. Las misiones 5 a 8 trabajan el estado y la identidad de los objetos. Las dos últimas combinan ambos bloques.

## Cómo jugar

Necesitas **JDK 21 y Maven 3.9 o posterior**. La primera ejecución descarga las dependencias de Maven. Abre la carpeta que contiene `pom.xml`.

| Acción | Comando |
|---|---|
| Probar una misión | `mvn -Dtest=juego.mision01.MisionTest test` |
| Probar toda la campaña | `mvn test` |
| Calcular la nota oficial | `mvn clean verify -Pnota` |
| Ejecutar una partida tras compilar | `java -cp target/classes juego.mision05.Partida` |

Cambia `mision01` por el número de la misión que estés preparando. El código que completas está en `src/main/java/juego/misionXX`. Conserva los paquetes, las firmas públicas, los nombres de los atributos indicados y las pruebas de `src/test/java`. Las plantillas compilan y los retos quedan pendientes hasta que implementes sus reglas.

## Zona 1 · Botín, inventario y eventos

### Misión 01 · Botín de élite

Completa `Botin.sumarBotinDeElite(int[] valoresBotin, int umbralRareza)`. Suma el valor de las piezas que **superen** el umbral. El resultado es `long`. Admite valores y umbrales negativos. Conserva el inventario original. Un inventario vacío devuelve `0L`. Si recibes `null`, lanza `IllegalArgumentException`.

**Prueba de partida.** Con el botín `[4, 9, 4, 12]` y el umbral `4`, devuelve `21L`. Con dos piezas de valor `Integer.MAX_VALUE` y umbral `0`, devuelve `4294967294L`.

### Misión 02 · Maldiciones al fondo de la mochila

Completa `Mochila.moverMaldicionesAlFondo(int[] mochila)`. Los negativos son objetos malditos, el cero es un hueco libre y los positivos son objetos normales. Devuelve un array nuevo de la misma longitud con los malditos al fondo. Conserva el orden relativo dentro de cada grupo y deja intacta la entrada. Incluso si la mochila está vacía o ya está ordenada, devuelve una referencia nueva. Rechaza `null` con `IllegalArgumentException`.

**Prueba de partida.** `[-2, 4, -1, 0, 4]` pasa a `[4, 0, 4, -2, -1]`. Cambiar una casilla de la copia deja intacta la mochila inicial.

### Misión 03 · Selección de rivales para la arena

Completa `Arena.contarRivalesEnRango(String niveles, int nivelMinimo, int nivelMaximo)`. El tablón guarda los niveles como enteros `int` separados por comas. Admite signos y espacios en blanco alrededor de cada nivel. Cuenta los rivales dentro del rango, incluidos ambos extremos. Rechaza con `IllegalArgumentException` el tablón nulo, vacío o en blanco, cualquier ficha vacía o inválida, los números fuera del rango de `int` y un nivel mínimo superior al máximo.

**Prueba de partida.** Con `" -2, +3, 5, 9 "` y el rango `[-2, 5]`, devuelve `3`. El tablón `"1,2,"` debe lanzar una excepción.

### Misión 04 · Cierre del portal de incursión

Completa `Portal.portalCerrado(LocalDateTime llegada, LocalDateTime inicioIncursion)`. El portal se cierra cuando faltan **menos de 12 horas**. Con 12 horas exactas sigue abierto y al llegar justo al inicio ya está cerrado. Compara los tiempos con precisión de nanosegundos. Lanza `IllegalArgumentException` si falta alguna fecha o si la llegada es posterior al inicio.

**Prueba de partida.** Si la incursión empieza a las `20:00`, llegar a las `08:00` devuelve `false`. Llegar a las `08:00:00.000000001` devuelve `true`.

## Zona 2 · Compañeros, equipo y recompensas

En las misiones 05 a 10, declara los atributos indicados como `private` y el identificador como `private final`. Un texto obligatorio se rechaza si es nulo, vacío o está en blanco. Lanza `IllegalArgumentException` para datos inválidos en el constructor. Usa `toString()` como ficha del objeto, con el formato indicado. Para `equals()`, compara objetos de la misma clase por su identificador, respetando mayúsculas y minúsculas. Usa ese mismo identificador en `hashCode()`.

Completa `Partida.main` ejecutando las acciones indicadas e imprimiendo sus resultados en el orden mostrado.

### Misión 05 · Reclutar un familiar

Crea `Familiar(String nombre, String especie)` con los atributos `String nombre` y `String especie`. Ambos textos son obligatorios. El nombre identifica al familiar. La ficha de Luna es `Luna | especie: cuervo`. `mostrarFicha()` imprime esa misma representación.

**Partida.** Recluta a Luna, un cuervo, y muestra su ficha. Recluta a otro familiar llamado Luna de especie zorro y muestra si ambos son iguales.

```text
Luna | especie: cuervo
Iguales: true
```

### Misión 06 · Llenar la bolsa de gemas

Crea `BolsaGemas(String propietario, int capacidad)` con `String propietario`, `int capacidad` e `int gemas`. El propietario identifica la bolsa, la capacidad debe ser positiva y el contenido inicial es cero. `guardar(int cantidad)` y `retirar(int cantidad)` devuelven `true` si completan la acción. Devuelven `false` y conservan el contenido si la cantidad es menor o igual a cero, si las gemas no caben o si faltan gemas para la retirada. Comprueba los límites aunque la cantidad sea `Integer.MAX_VALUE`. La ficha muestra propietario, capacidad y gemas.

**Partida.** Crea la bolsa de Luna con capacidad 10, intenta guardar 8, guardar 3 y retirar 8. Imprime el resultado de cada acción y la ficha final.

```text
true
false
true
Luna | capacidad: 10 | gemas: 0
```

### Misión 07 · Recargar el escudo rúnico

Crea `EscudoRunico(String nombre, int energia)` con `String nombre` e `int energia`. El nombre identifica al escudo. La energía inicial va de 0 a 100, incluidos. `bloquear()` cuesta 25 puntos y devuelve `true` si bloquea. Si falta carga, devuelve `false` y conserva la energía. `recargar()` añade 40 puntos hasta un máximo de 100 y devuelve la carga resultante. La ficha inicial de un escudo con 25 puntos es `Égida | energía: 25`.

**Partida.** Crea a Égida con 25 puntos. Imprime el resultado de dos bloqueos y tres recargas en ese orden.

```text
true
false
40
80
100
```

### Misión 08 · Reclamar el cofre del jefe

Crea `CofreJefe(String runa, int recompensa)` con `String runa`, `int recompensa` y `boolean abierto`. La runa identifica al cofre. La recompensa debe ser positiva. El cofre empieza sellado. `abrir()` entrega la recompensa al romper el sello y devuelve cero en las aperturas posteriores. El valor original del botín queda guardado. La ficha del cofre sellado es `LUX | recompensa: 75 | abierto: false`. Tras abrirlo, la última parte pasa a `abierto: true`.

**Partida.** Abre tres veces el cofre LUX con 75 monedas e imprime los resultados. Compara el cofre abierto con otro que tenga la misma runa y siga sellado.

```text
75
0
0
Iguales: true
```

## Zona 3 · Combates de jefe

### Misión 09 · Inscripción en el gremio

Crea `Aventurero(String alias, LocalDate fechaIngreso)` con `String alias` y `LocalDate fechaIngreso`. El alias identifica al aventurero y la fecha es obligatoria. `inicioMesIngreso()` devuelve el primer día del mes de ingreso. La ficha de ejemplo es `Águila | ingreso: 2024-02-29`.

En la clase `Alias`, completa `contarVocalesDelAlias(String alias)`. Cuenta solo `a e i o u á é í ó ú ü` y sus mayúsculas. Ignora la `y`, otros símbolos y las marcas combinantes. El texto vacío devuelve cero y `null` lanza `IllegalArgumentException`.

**Partida.** Inscribe a Águila el 29 de febrero de 2024. Imprime cuántas vocales tiene su alias y cuándo empezó su mes de ingreso.

```text
4
2024-02-01
```

### Misión 10 · Retirada de una incursión

Crea `InscripcionIncursion(String codigo, LocalDateTime inicio)` con `String codigo`, `LocalDateTime inicio` y `boolean retirada`. El código identifica la inscripción y el inicio es obligatorio. La inscripción empieza activa. La ficha de ejemplo es `RAID-1 | inicio: 2026-07-02T20:00 | retirada: false`. Usa la representación ISO que devuelve `LocalDateTime.toString()`.

`static boolean puedeRetirarse(LocalDateTime solicitud, LocalDateTime inicio)` permite retirarse si faltan **24 horas o más**, con precisión de nanosegundos. Lanza `IllegalArgumentException` si alguna fecha es nula o la solicitud es posterior al inicio. `retirarse(LocalDateTime solicitud)` aplica esa misma validación incluso si la plaza ya se retiró. Devuelve `true` y marca la plaza retirada solo cuando el plazo se cumple y la inscripción sigue activa. En el resto de solicitudes válidas devuelve `false` y conserva el estado.

**Partida.** Usa el inicio `2026-07-02T20:00`. Usa una inscripción nueva para la solicitud con 23 h 59 min de antelación y otra inscripción para la solicitud con 24 h exactas. Repite la solicitud válida sobre esta segunda inscripción.

```text
false
true
false
```

## Propuesta de evaluación

Cada misión vale **1,00 punto**. La campaña completa suma **10,00 puntos**.

| Bloque por misión | Máximo | Regla |
|---|---:|---|
| Funcionamiento | 0,80 | Diez pruebas oficiales. Cada prueba superada vale 0,08 puntos. Una prueba solo cuenta si supera todas sus comprobaciones. |
| Javadoc | 0,20 | El perfil revisa la documentación de todas las misiones. Cada misión necesita superar al menos 8 de sus 10 pruebas para puntuar en este bloque. Desde ese umbral, cada criterio completo aporta 0,05 puntos. |

| Criterio de Javadoc | Puntos | Qué comprueba el perfil |
|---|---:|---|
| Clases | 0,05 | Descripción, `@author` con al menos tres letras y sin el marcador `Alumno`, `Alumna` o `Tu nombre`, y `@version` con un número. Incluye las clases auxiliares y `Partida` cuando se piden. |
| Atributos, constructores y métodos | 0,05 | Descripciones de los atributos y declaraciones que pide la misión, incluidas las sobrescrituras y el `main` cuando corresponda. Cada descripción debe contener al menos 15 letras. |
| Parámetros y retornos | 0,05 | Un `@param` por parámetro, con su nombre exacto. Un `@return` para los métodos con retorno. Cada descripción debe contener al menos ocho letras. Los constructores y los métodos `void` carecen de `@return`. |
| Excepciones | 0,05 | `@throws IllegalArgumentException` o `@exception` en los métodos y constructores que el enunciado indica que la lanzan. La descripción debe contener al menos ocho letras. |

Usa bloques Javadoc `/** ... */` unidos a su declaración. Escribe descripciones de clase con al menos 15 letras. Los marcadores `TODO`, `FIXME` y los textos de documentación pendiente no cuentan. El corrector comprueba estructura y contenido mínimo. En una revisión docente se puede comprobar que los textos describan las reglas reales del juego.

- **7/10 pruebas y Javadoc completo** → 0,56 puntos.
- **8/10 pruebas y Javadoc completo** → 0,84 puntos.
- **8/10 pruebas y tres criterios de Javadoc** → 0,79 puntos.
- **10/10 pruebas y Javadoc completo** → 1,00 punto.

`mvn clean verify -Pnota` crea `target/nota.md` con la nota total, el desglose por misión, las pruebas pendientes y el diagnóstico de cada criterio de Javadoc. El perfil permite que termine la evaluación cuando hay pruebas fallidas. Si el proyecto no compila, corrige el error y vuelve a ejecutar el comando. Las pruebas fallidas, omitidas o ausentes suman cero.

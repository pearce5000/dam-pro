# Rúbrica · Unidad 4 · Tarea 3

Cada una de las diez misiones vale **1,00 punto**. La tarea se califica sobre **10,00 puntos**.

| Bloque | Por misión | En toda la tarea |
|---|---:|---:|
| Funcionamiento con las pruebas oficiales | 0,80 | 8,00 |
| Documentación Javadoc | 0,20 | 2,00 |
| Total | 1,00 | 10,00 |

## Funcionamiento

La puntuación de cada misión es **0,80 × pruebas superadas ÷ pruebas oficiales de la misión**. Una prueba fallida, con error, omitida, ausente o duplicada aporta cero puntos. `rubrica.json` identifica los métodos oficiales y el módulo que genera sus resultados. Las 39 pruebas se reparten por misión y cada misión aporta el mismo máximo.

## Javadoc

El Javadoc puntúa si se supera **al menos el 80 %** de las pruebas de la misión. Cada criterio marcado como `OK` suma **0,05 puntos**. `NO` y `PENDIENTE` aportan cero puntos. El profesorado revisa el código y registra los resultados en `javadoc-nota.json`.

| Criterio | Evidencia |
|---|---|
| Clases | Cada clase evaluable explica su responsabilidad e incluye `@author` y `@version`. |
| Constructores y métodos | Se describen los tres constructores y las operaciones exigidas, incluidos `equals()`, `hashCode()` y `toString()` donde corresponda. |
| Parámetros y retornos | `@param` describe cada parámetro con su nombre en `camelCase`. `@return` aclara el resultado y cuándo se devuelve `true` o `false`. |
| Validaciones | `@throws` indica la excepción y la condición concreta que la provoca en los constructores y métodos que validan argumentos. |

| Misión | Pruebas oficiales | Mínimo para puntuar Javadoc |
|---|---:|---:|
| 1. Garaje | 4 | 4 |
| 2. Plataformas | 4 | 4 |
| 3. Cámara secreta | 4 | 4 |
| 4. Batería | 4 | 4 |
| 5. Contrarreloj | 4 | 4 |
| 6. Barra de vida | 4 | 4 |
| 7. Mercader | 4 | 4 |
| 8. Sala | 4 | 4 |
| 9. Arcade | 4 | 4 |
| 10. Drones | 3 | 3 |
| **Total** | **39** | |

## Cálculo e informe

Por ejemplo, en una misión de cuatro pruebas, tres aciertos aportan `0,60` de funcionamiento y `0,00` de Javadoc. Con los cuatro aciertos y tres criterios de documentación cumplidos se obtiene `0,95` sobre `1,00`.

La nota de la tarea se calcula sumando las puntuaciones de las diez misiones y redondeando el resultado a dos decimales. Los subtotales del informe se muestran a dos decimales para su lectura. Sigue el [README](README.md) para generar el informe Markdown y JSON.

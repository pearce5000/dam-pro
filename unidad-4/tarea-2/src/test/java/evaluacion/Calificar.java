package evaluacion;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.xml.parsers.DocumentBuilderFactory;
import org.w3c.dom.Element;

public final class Calificar {
    private static final int PRUEBAS_POR_MISION = 10;
    private static final int UMBRAL_JAVADOC = 8;
    private static final Pattern PLAZA_PRUEBA = Pattern.compile("^prueba(0[1-9]|10)_[A-Za-z0-9]+(?:\\(\\))?$");

    private Calificar() {
    }

    public static void main(String[] args) throws Exception {
        Path raiz = Path.of(args[0]);
        Path destino = Path.of(args[1]);
        Path informes = Path.of(args[2]);

        if (!Files.isDirectory(informes)) {
            throw new IllegalStateException("Faltan los resultados de esta partida. Ejecuta mvn clean verify -Pnota con los tests activos.");
        }

        DocumentBuilderFactory xml = DocumentBuilderFactory.newInstance();
        xml.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);

        List<String> resumen = new ArrayList<>();
        List<String> detalle = new ArrayList<>();
        resumen.add("# Nota de la campaña");
        resumen.add("");
        resumen.add("| Misión | Pruebas | Juego / 0,80 | Javadoc / 0,20 | Nota / 1,00 |");
        resumen.add("|---|---:|---:|---:|---:|");

        int total = 0;
        int totalCorrectas = 0;
        for (int mision = 1; mision <= 10; mision++) {
            String paquete = String.format(Locale.ROOT, "mision%02d", mision);
            String clase = "juego." + paquete + ".MisionTest";
            String[] estados = leerEstados(xml, informes.resolve("TEST-" + clase + ".xml"), clase);
            int correctas = (int) Arrays.stream(estados).filter("superada"::equals).count();
            int juego = 8 * correctas;
            var documentacion = RevisarJavadoc.revisar(raiz.resolve("src/main/java/juego").resolve(paquete), mision);
            int javadoc = correctas >= UMBRAL_JAVADOC ? documentacion.criteriosCumplidos() * 5 : 0;
            total += juego + javadoc;
            totalCorrectas += correctas;
            resumen.add("| %02d | %d/10 | %s | %s | %s |".formatted(
                mision, correctas, puntos(juego), puntos(javadoc), puntos(juego + javadoc)));

            detalle.add("");
            detalle.add("## Misión %02d".formatted(mision));
            detalle.add("");
            var pendientes = new ArrayList<String>();
            for (int i = 0; i < estados.length; i++) {
                if (!estados[i].equals("superada")) {
                    pendientes.add("%02d (%s)".formatted(i + 1, estados[i]));
                }
            }
            if (!pendientes.isEmpty()) {
                detalle.add("Pruebas pendientes — " + String.join(", ", pendientes) + ".");
            }
            detalle.add(correctas >= UMBRAL_JAVADOC ? "Javadoc puntuable." : "Javadoc sin puntos por quedar por debajo de 8/10.");
            detalle.add("");
            detalle.addAll(documentacion.lineas());
        }

        resumen.add("");
        resumen.add("**Pruebas superadas " + totalCorrectas + "/100**");
        resumen.add("");
        resumen.add("**Nota final " + puntos(total) + "/10,00**");
        String salida = String.join("\n", resumen) + "\n" + String.join("\n", detalle) + "\n";
        Files.createDirectories(destino);
        Files.writeString(destino.resolve("nota.md"), salida, StandardCharsets.UTF_8);
        System.out.println(String.join("\n", resumen));
        System.out.println("Detalle en " + destino.resolve("nota.md"));
    }

    private static String[] leerEstados(DocumentBuilderFactory xml, Path informe, String clase) throws Exception {
        String[] estados = new String[PRUEBAS_POR_MISION];
        Arrays.fill(estados, "ausente");
        if (!Files.isRegularFile(informe)) {
            return estados;
        }
        var casos = xml.newDocumentBuilder().parse(informe.toFile()).getElementsByTagName("testcase");
        for (int i = 0; i < casos.getLength(); i++) {
            Element caso = (Element) casos.item(i);
            var plaza = PLAZA_PRUEBA.matcher(caso.getAttribute("name"));
            if (clase.equals(caso.getAttribute("classname")) && plaza.matches()) {
                int indice = Integer.parseInt(plaza.group(1)) - 1;
                estados[indice] = estados[indice].equals("ausente") ? estadoDe(caso) : "duplicada";
            }
        }
        return estados;
    }

    private static String estadoDe(Element caso) {
        if (caso.getElementsByTagName("failure").getLength() > 0) {
            return "fallida";
        }
        if (caso.getElementsByTagName("error").getLength() > 0) {
            return "error";
        }
        if (caso.getElementsByTagName("skipped").getLength() > 0) {
            return "omitida";
        }
        return "superada";
    }

    private static String puntos(int centesimas) {
        return String.format(Locale.ROOT, "%d,%02d", centesimas / 100, centesimas % 100);
    }
}

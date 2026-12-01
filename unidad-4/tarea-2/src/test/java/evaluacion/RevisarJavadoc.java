package evaluacion;

import com.sun.source.doctree.AuthorTree;
import com.sun.source.doctree.DocCommentTree;
import com.sun.source.doctree.DocTree;
import com.sun.source.doctree.ParamTree;
import com.sun.source.doctree.ReturnTree;
import com.sun.source.doctree.ThrowsTree;
import com.sun.source.doctree.VersionTree;
import com.sun.source.tree.ClassTree;
import com.sun.source.tree.CompilationUnitTree;
import com.sun.source.tree.MethodTree;
import com.sun.source.tree.Tree;
import com.sun.source.tree.VariableTree;
import com.sun.source.util.DocTrees;
import com.sun.source.util.JavacTask;
import com.sun.source.util.TreePath;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Pattern;
import javax.lang.model.element.Modifier;
import javax.tools.ToolProvider;

final class RevisarJavadoc {
    private static final Pattern BORRADOR = Pattern.compile("(?iu)\\b(TODO|FIXME|por documentar|pendiente de (implementar|documentar))\\b");

    private static final List<Clase> CLASES = List.of(
        new Clase(1, "Botin", "", "sumarBotinDeElite(int[],int)!"),
        new Clase(2, "Mochila", "", "moverMaldicionesAlFondo(int[])!"),
        new Clase(3, "Arena", "", "contarRivalesEnRango(String,int,int)!"),
        new Clase(4, "Portal", "", "portalCerrado(LocalDateTime,LocalDateTime)!"),
        modelo(5, "Familiar", "nombre especie", "String,String", "mostrarFicha()"),
        modelo(6, "BolsaGemas", "propietario capacidad gemas", "String,int", "guardar(int) retirar(int)"),
        modelo(7, "EscudoRunico", "nombre energia", "String,int", "bloquear() recargar()"),
        modelo(8, "CofreJefe", "runa recompensa abierto", "String,int", "abrir()"),
        modelo(9, "Aventurero", "alias fechaIngreso", "String,LocalDate", "inicioMesIngreso()"),
        new Clase(9, "Alias", "", "contarVocalesDelAlias(String)!"),
        modelo(10, "InscripcionIncursion", "codigo inicio retirada", "String,LocalDateTime", "puedeRetirarse(LocalDateTime,LocalDateTime)! retirarse(LocalDateTime)!")
    );

    private static Clase modelo(int mision, String nombre, String atributos, String parametros, String metodos) {
        String constructor = "<init>(" + parametros + ")!";
        return new Clase(mision, nombre, atributos, constructor + " " + metodos + " toString() equals(Object) hashCode()");
    }

    private record Clase(int mision, String nombre, String atributos, String metodos) {
    }

    record Informe(int criteriosCumplidos, List<String> lineas) {
    }

    private final List<String> clases = new ArrayList<>();
    private final List<String> miembros = new ArrayList<>();
    private final List<String> etiquetas = new ArrayList<>();
    private final List<String> excepciones = new ArrayList<>();

    static Informe revisar(Path directorio, int mision) throws Exception {
        var revision = new RevisarJavadoc();
        var esperadas = new ArrayList<>(CLASES.stream().filter(clase -> clase.mision() == mision).toList());
        if (mision >= 5) {
            esperadas.add(new Clase(mision, "Partida", "", "main(String[])"));
        }

        var compilador = ToolProvider.getSystemJavaCompiler();
        if (compilador == null) {
            throw new IllegalStateException("Usa Maven con un JDK 21, que incluye el compilador de Java.");
        }

        try (var archivos = compilador.getStandardFileManager(null, Locale.ROOT, StandardCharsets.UTF_8)) {
            var rutas = esperadas.stream()
                .map(clase -> directorio.resolve(clase.nombre() + ".java"))
                .filter(Files::isRegularFile)
                .toList();
            var tarea = (JavacTask) compilador.getTask(null, archivos, null, List.of("-proc:none"), null,
                archivos.getJavaFileObjectsFromPaths(rutas));
            var unidades = rutas.isEmpty() ? List.<CompilationUnitTree>of() : tarea.parse();
            DocTrees docs = DocTrees.instance(tarea);
            for (Clase clase : esperadas) {
                TreePath rutaClase = null;
                for (var unidad : unidades) {
                    for (var declaracion : unidad.getTypeDecls()) {
                        if (declaracion instanceof ClassTree arbol && arbol.getSimpleName().contentEquals(clase.nombre())) {
                            rutaClase = new TreePath(new TreePath(unidad), arbol);
                        }
                    }
                }
                revision.revisarClase(clase, rutaClase, docs);
            }
        }
        return revision.informe();
    }

    private void revisarClase(Clase clase, TreePath ruta, DocTrees docs) {
        DocCommentTree doc = ruta == null ? null : docs.getDocCommentTree(ruta);
        if (!descripcion(doc)
            || tags(doc).stream().noneMatch(tag -> tag instanceof AuthorTree autor
                && texto(autor.getName().toString(), 3)
                && !autor.getName().toString().strip().matches("(?iu)alumno|alumna|tu nombre"))
            || tags(doc).stream().noneMatch(tag -> tag instanceof VersionTree version
                && version.getBody().toString().matches(".*[0-9].*")
                && !BORRADOR.matcher(version.getBody().toString()).find())) {
            clases.add(clase.nombre());
        }

        var declaraciones = ruta == null ? List.<Tree>of() : ((ClassTree) ruta.getLeaf()).getMembers();
        if (!clase.atributos().isBlank()) {
            for (String nombre : clase.atributos().split(" ")) {
                var atributo = declaraciones.stream().filter(arbol -> arbol instanceof VariableTree variable
                    && variable.getName().contentEquals(nombre)).findFirst();
                if (atributo.isEmpty() || !descripcion(docs.getDocCommentTree(new TreePath(ruta, atributo.get())))) {
                    miembros.add(clase.nombre() + "." + nombre);
                }
            }
        }

        for (String regla : clase.metodos().split(" ")) {
            boolean valida = regla.endsWith("!");
            String firma = valida ? regla.substring(0, regla.length() - 1) : regla;
            var metodo = declaraciones.stream().filter(arbol -> arbol instanceof MethodTree miembro
                && miembro.getModifiers().getFlags().contains(Modifier.PUBLIC)
                && firma(miembro).equals(firma))
                .map(arbol -> (MethodTree) arbol).findFirst().orElse(null);
            String referencia = clase.nombre() + "." + firma.replace("<init>", clase.nombre());
            revisarMetodo(referencia, metodo, metodo == null ? null : docs.getDocCommentTree(new TreePath(ruta, metodo)), valida);
        }
    }

    private static String firma(MethodTree metodo) {
        var tipos = metodo.getParameters().stream()
            .map(parametro -> parametro.getType().toString().replace("java.lang.", "").replace("java.time.", ""))
            .toList();
        return metodo.getName() + "(" + String.join(",", tipos) + ")";
    }

    private void revisarMetodo(String nombre, MethodTree metodo, DocCommentTree doc, boolean valida) {
        if (!descripcion(doc)) {
            miembros.add(nombre);
        }
        if (metodo == null) {
            etiquetas.add(nombre);
        } else {
            var parametros = metodo.getParameters().stream().map(p -> p.getName().toString()).sorted().toList();
            var documentados = tags(doc).stream().filter(tag -> tag instanceof ParamTree)
                .map(tag -> (ParamTree) tag)
                .filter(tag -> !tag.isTypeParameter() && texto(tag.getDescription().toString(), 8))
                .map(tag -> tag.getName().toString()).sorted().toList();
            boolean devuelveValor = metodo.getReturnType() != null && !metodo.getReturnType().toString().equals("void");
            var retornos = tags(doc).stream().filter(tag -> tag instanceof ReturnTree).map(tag -> (ReturnTree) tag).toList();
            boolean retornoCorrecto = devuelveValor
                ? retornos.size() == 1 && texto(retornos.getFirst().getDescription().toString(), 8)
                : retornos.isEmpty();
            long cantidadParam = tags(doc).stream().filter(tag -> tag instanceof ParamTree).count();
            if (!parametros.equals(documentados) || cantidadParam != parametros.size() || !retornoCorrecto) {
                etiquetas.add(nombre);
            }
        }
        if (valida && tags(doc).stream().noneMatch(tag -> tag instanceof ThrowsTree excepcion
            && excepcion.getExceptionName().toString().matches("(java\\.lang\\.)?IllegalArgumentException")
            && texto(excepcion.getDescription().toString(), 8))) {
            excepciones.add(nombre);
        }
    }

    private static boolean descripcion(DocCommentTree doc) {
        return doc != null && texto(doc.getFullBody().toString(), 15);
    }

    private static boolean texto(String valor, int minimo) {
        return !BORRADOR.matcher(valor).find() && valor.codePoints().filter(Character::isLetter).count() >= minimo;
    }

    private static List<? extends DocTree> tags(DocCommentTree doc) {
        return doc == null ? List.of() : doc.getBlockTags();
    }

    private Informe informe() {
        var grupos = List.of(clases, miembros, etiquetas, excepciones);
        var nombres = List.of("Descripción de clases, @author y @version",
            "Descripción de atributos, constructores y métodos", "Etiquetas @param y @return",
            "Etiquetas @throws de las validaciones");
        var lineas = new ArrayList<String>();
        int cumplidos = 0;
        for (int i = 0; i < grupos.size(); i++) {
            var faltas = grupos.get(i);
            if (faltas.isEmpty()) {
                cumplidos++;
                lineas.add("- " + nombres.get(i) + " — cumple.");
            } else {
                lineas.add("- " + nombres.get(i) + " — revisar " + String.join(", ", faltas) + ".");
            }
        }
        return new Informe(cumplidos, lineas);
    }
}

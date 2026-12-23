package ies.puerto.es.reto7;

// TODO: JavaDoc de la clase.
public class Reto7 {
    // TODO: JavaDoc y demostración con caso correcto y caso límite.
    public static void main(String[] args) {
        // TODO: Crear objetos, ejecutar operaciones y mostrar resultados.
        Aventurero aventurero = new Aventurero();
        aventurero.recoger(new Objeto("gema01"));
        System.out.println(aventurero.getInventario().contar());
        System.out.println(aventurero.recoger(new Objeto("gema01")));
    }
}

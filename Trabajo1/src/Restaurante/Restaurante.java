package Restaurante;

public class Restaurante {
    private String nombre;

    public Restaurante(String nombre) {
        this.nombre = nombre;
    }

    public void servirComida(String comida) {
        System.out.println("Sirviendo " + comida);
    }
}

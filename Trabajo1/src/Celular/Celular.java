package Celular;

public class Celular {
    String marca;
    int bateria;

    public Celular(String marca) {
        this.marca = marca;
        bateria = 100;
    }

    public void usar(int porcentaje) {
        bateria -= porcentaje;
    }
}

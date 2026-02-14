package Coche;

public class Coche {
    private String marca;
    private int velocidad;

    public Coche(String marca) {
        this.marca = marca;
    }

    public void acelerar(int incremento) {
        velocidad += incremento;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {
        this.velocidad = velocidad;
    }
}
package geometria.pkg2.ejercicio;

public class Circulo extends Figura {

     public static final double PI = Math.PI;
    private double radio;

    public Circulo(String nombre,double radio) {
        super(nombre);
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return PI * radio * radio;
    }

}

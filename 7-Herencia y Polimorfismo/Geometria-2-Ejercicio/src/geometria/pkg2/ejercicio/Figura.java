package geometria.pkg2.ejercicio;

public abstract class Figura {

    private String nombre;

    public Figura(String nombre) {
        this.nombre = nombre;
    }

    public abstract double calcularArea();
    
    public void mostrarArea() {
        System.out.println("--------------------");
        System.out.println("Figura: " + this.nombre);
        System.out.println("Area" + calcularArea());
    }
}

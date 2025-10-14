package animal.pkg4.ejercicio;

public abstract class Animal {

    private String raza;
    private String nombre;
    private int edad;

    public Animal(String raza, String nombre, int edad) {
        this.raza = raza;
        this.nombre = nombre;
        this.edad = edad;
    }

    public String getRaza() {
        return raza;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }
    
    public abstract void hacerSonido();
    
    public abstract  void describirAnimal();
    
}

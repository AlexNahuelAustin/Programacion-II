package animal.pkg4.ejercicio;

public class Perro extends Animal {

    public Perro(String raza, String nombre, int edad) {
        super(raza, nombre, edad);
    }

    @Override
    public void hacerSonido() {
        System.out.println("Miauuu miauu");
    }

    @Override
    public void describirAnimal() {
        System.out.println("----------------------------------");
        System.out.println("Raza: " + super.getRaza());
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Edad: " + super.getEdad());
    }
}

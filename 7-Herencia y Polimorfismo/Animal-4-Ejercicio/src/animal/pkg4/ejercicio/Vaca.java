package animal.pkg4.ejercicio;

public class Vaca extends Animal{

    public Vaca(String raza, String nombre, int edad) {
        super(raza, nombre, edad);
    }

    @Override
        public void hacerSonido(){
            System.out.println("Muuuuuuu");
        }
    
    @Override
        public   void describirAnimal(){
            System.out.println("----------------------------------");
            System.out.println("Raza: " + super.getRaza());
            System.out.println("Nombre: " + super.getNombre());
            System.out.println("Edad: " + super.getEdad());
        }
}

package ejercicio.pkg1.vehiculo;

public class Principal {

    
    public static void main(String[] args) {
       
        Auto auto1 = new Auto(4, "Toyota","Corrolla");
        Auto auto2 = new Auto(2, "Ferrari","F8 Tributo");
        
        auto1.mostrarInfo();
        System.out.println("");
        auto2.mostrarInfo();
        
    }

}

package geometria.pkg2.ejercicio;

public class Geometria2Ejercicio {

    public static void main(String[] args) {

        // Creamos el array de figuras
        Figura[] figuras = new Figura[4];
        
        // Agramos las figuras al array
        figuras[0] = new Circulo("Circulo", 15);
        figuras[1] = new Rectangulo("Rectangulo", 15.25, 8);
        figuras[2] = new Rectangulo("Rectangulo",21, 12.5);
        figuras[3] = new Circulo("Circulo", 23.15);
        
        // Usamos bucle for each
        for (Figura figura : figuras) {
            System.out.println("");
          figura.mostrarArea();
        }
        
    }

}

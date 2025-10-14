package animal.pkg4.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class Animal4Ejercicio {

    public static void main(String[] args) {
        // Inicialozamos la lista
        List<Animal> listaAnimales = new ArrayList<>();

        // agregamos las lista por pantalla
        listaAnimales.add(new Vaca("Holstein", "Lola", 8));
        listaAnimales.add(new Vaca("Jersey", "Vivi", 2));
        listaAnimales.add(new Perro("Labrador", "Coco", 7));
        listaAnimales.add(new Perro("Pastor Aleman", "Lulu", 7));
        listaAnimales.add(new Gato("Siames", "Milo", 4));
        listaAnimales.add(new Vaca("Persa", "Mimi", 10));
        
        
        for (Animal listaAnimale : listaAnimales) {
            System.out.println("");
            listaAnimale.describirAnimal();
            listaAnimale.hacerSonido();
        }
    }

}

package bliblotecaejercicio;

import java.util.List;

public class BiblotecaEjercicio {

    public static void main(String[] args) {
        // Creamos los Autores
        Autor autor1 = new Autor("L0001", "Gabriel García Márquez", "Colombiano");
        Autor autor2 = new Autor("L0002", "Julio Cortázar", "Argentino");
        Autor autor3 = new Autor("L0003", "Isabel Allende", "Chilena");

        // Creamos la bibliteca y los libro
        Bibloteca bibloteca = new Bibloteca("Universidad Nacional de Cordoba");
        bibloteca.agregarLibro("GGM0001", "Cien años de soledad", 1967, autor1);
        bibloteca.agregarLibro("JC0001", " Historias de cronopios y de famas", 1962, autor2);
        bibloteca.agregarLibro("JC0002", " Rayuela ", 1963, autor2);
        bibloteca.agregarLibro("IA00001", "La casa de los espíritus", 1982, autor3);
        bibloteca.agregarLibro("IA00002", "Eva Luna", 1987, autor3);

        // Mostramos por consola la lista de libros
        bibloteca.listarLibros();
        // Alamcenamos el resultado en una variable
        Libro libroEncontrado = bibloteca.buscarLibroPorIsbn("IA00001");
        // usamos un if para commprobar si existe ese libro
        if (libroEncontrado != null) {
            libroEncontrado.mostrarInfo();
        } else {
            System.out.println("ERROR. El ISBN proporcionado no se encontró en la biblioteca.");
        }

        // Eliminamos un libro de la bibloteca
        bibloteca.eliminarLibro("JC0001");
        // Mostramo por consola la cantidad de libros de bibloteca
        bibloteca.obtenerCantidadLibros();

        // declaramos la variable año y el lista para filtrar por año
        int anioBuscado = 1987;
        List<Libro> librosDeEseAnio = bibloteca.filtrarLibrosPorAnio(anioBuscado);

        System.out.println("--- Libros publicados en " + anioBuscado + " ---");
        for (Libro libro : librosDeEseAnio) {
            libro.mostrarInfo();
        }

        bibloteca.mostrarAutoresDisponibles();

    }

}

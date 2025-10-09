package bliblotecaejercicio;

import java.util.ArrayList;
import java.util.List;

public class Bibloteca {

    private String nombre;
    private List<Libro> libros;

    public Bibloteca(String nombre) {
        this.nombre = nombre;
        this.libros = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void agregarLibro(String isbn, String titulo, int anioPublicacion, Autor autor) {
        Libro libro = new Libro(isbn, titulo, anioPublicacion);
        libro.setAutor(autor);
        libros.add(libro);
    }

    public void listarLibros() {
        System.out.println("bibloteca " + this.nombre);
        for (Libro libro : libros) {
            System.out.println("----------------------------");
            libro.mostrarInfo();
            System.out.println("");
        }
    }

    public Libro buscarLibroPorIsbn(String isbn) {
        for (Libro libro : libros) {
            if (libro.getIsbn().equals(isbn)) {
                return libro;
            }
        }
        return null;
    }

    public void eliminarLibro(String isbn) {
        Libro libroAEliminar = this.buscarLibroPorIsbn(isbn);
        if (libroAEliminar != null) {
            this.libros.remove(libroAEliminar);
            System.out.println("---LIBRO ELIMINADO---");
            System.out.println("");
            libroAEliminar.mostrarInfo();

        } else {
            System.out.println("ERROR: No se encontró un libro con ISBN " + isbn + ".");
        }
    }

    public int obtenerCantidadLibros() {
        int cantLibros = this.libros.size();
        System.out.println("La cantidad de libro de bibloteca de " + this.nombre + ": " + cantLibros);
        return cantLibros;
    }

    public List<Libro> filtrarLibrosPorAnio(int anio) {
        List<Libro> libroFiltradoPorAnio = new ArrayList<>();
        for (Libro libro : libros) {
            if (libro.getAnioPublicacion() == anio) {
                libroFiltradoPorAnio.add(libro);
            }

        }
        return libroFiltradoPorAnio;
    }
  public void mostrarAutoresDisponibles(){
      List<Autor> autores = new ArrayList<>();
      for (Libro libro : libros) {
          Autor autorActual = libro.getAutor();
          if (!autores.contains(autorActual)) {
              autores.add(autorActual);
          }
      }
      // mostramos por consola los autores
    System.out.println("\n--- AUTORES DISPONIBLES (" + autores.size() + " autores) ---");
    for (Autor autor : autores) {
        autor.mostrarInfo(); // Llama al método de la clase Autor
        System.out.println("---------------------------------");
    }
  }
    

}

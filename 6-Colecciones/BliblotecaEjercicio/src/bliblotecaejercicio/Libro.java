package bliblotecaejercicio;

public class Libro {
    
    private String isbn;
    private String titulo; 
    private int anioPublicacion;
    private  Autor autor;

    public Libro(String isbn, String titulo, int anioPublicacion) {
        this.isbn = isbn;
        this.titulo = titulo;
        this.anioPublicacion = anioPublicacion;
    }

    public int getAnioPublicacion() {
        return anioPublicacion;
        
    }

    public Autor getAutor() {
        return autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }
    
    
  public void mostrarInfo() {
        System.out.println("isbn del libro: " + this.isbn);
        System.out.println("titulo: " + this.titulo);
        System.out.println("año de publicacion: " + this.anioPublicacion);
        autor.mostrarInfo();
        
    }
}

package bliblotecaejercicio;

public class Autor {

    private String id;
    private String nombre;
    private String nacionalidad;

    public Autor(String id, String nombre, String nacionalidad) {
        this.id = id;
        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
    }
    
    public void mostrarInfo() {
        System.out.println("id del autor: " + this.id);
        System.out.println("Nombre del autor: " + this.nombre);
        System.out.println("Nacionalidad del autor: " + this.nacionalidad);
        
    }
    
}

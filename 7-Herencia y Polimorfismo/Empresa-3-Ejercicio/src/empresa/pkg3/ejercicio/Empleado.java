package empresa.pkg3.ejercicio;

import java.util.List;

public abstract class Empleado {

    private String id;
    private String nombre;
    private String apellido;

    public Empleado(String id, String nombre, String apellido) {
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public abstract double calcularSueldo();

}

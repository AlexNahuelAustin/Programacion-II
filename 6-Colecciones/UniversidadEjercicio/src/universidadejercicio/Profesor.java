package universidadejercicio;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Profesor {

    private String id;
    private String nombre;
    private String especialidad;
    private List<Curso> cursos = new ArrayList<>();

    public Profesor(String id, String nombre, String especialidad) {
        this.id = id;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public List<Curso> getCursos() {
        return Collections.unmodifiableList(cursos);
    }

    public void agregarCurso(Curso curso) {
        if (curso != null && !this.cursos.contains(curso)) {
            cursos.add(curso);
            curso.setProfesor(this);
        }
    }

    public void eliminarCurso(Curso curso) {
        if (this.cursos.contains(curso)) {
            this.cursos.remove(curso);
            if (curso.getProfesor() == this) {
                curso.setProfesor(null);
            }
        }
    }

    public void mostrarInfo() {
        System.out.println("-------------------------------------");
        System.out.println("---INFORMACIÓN DEL PROFESOR---");
        System.out.println("ID: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Especialidad: " + this.especialidad);
        System.out.println("Cursos asignados: " + this.cursos.size());

        if (this.cursos.isEmpty()) {
            System.out.println("No tiene cursos asignados");
        } else {
            System.out.println("Lista de cursos:");
            for (Curso curso : this.cursos) {
                System.out.println("  - " + curso.getCodigo() + ": " + curso.getNombre());
            }
        }
    }

    public void listarCursos() {
        System.out.println("Datos del profesor");
        System.out.println("id: " + this.id);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Especialidad: " + this.especialidad);
        System.out.println("Curso a su cargo");

        if (cursos.isEmpty()) {
            System.out.println("No tiene cursos asignados");
        } else {
            for (Curso curso : cursos) {
                System.out.println("Codigo del curso: " + curso.getCodigo());
                System.out.println("Nombre del curso: " + curso.getNombre());
            }
        }
    }

}

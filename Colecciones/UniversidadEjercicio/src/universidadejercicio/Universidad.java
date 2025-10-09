package universidadejercicio;

import java.util.ArrayList;
import java.util.List;

public class Universidad {

    private String nombre;
    private List<Profesor> profesores = new ArrayList<>();
    private List<Curso> cursos = new ArrayList<>();

    public Universidad(String nombre) {
        this.nombre = nombre;

    }

    public void mostrarInfo() {
        System.out.println("-------------------------------------");
        System.out.println("---INFORMACIÓN DE LA UNIVERSIDAD---");
        if (profesores.isEmpty()) {
            System.out.println("No hay profesores en la universidad");
            return;
        }

        for (Profesor profesor : profesores) {
            profesor.mostrarInfo();
            System.out.println();
        }
    }

    public void listarProfesores() {
        System.out.println("---LISTA DE PROFESORES---");
        for (Profesor profesor : this.profesores) {
            profesor.mostrarInfo();
        }
    }

    public void listarCursos() {
        System.out.println("---LISTA DE CURSOS---");
        for (Curso curso : cursos) {
            curso.mostrarInfo();
        }
    }

    public void agregarProfesor(Profesor profe) {
        if (profe != null && !this.profesores.contains(profe)) {
            profesores.add(profe);
        }
    }

    public void agregarCurso(Curso curso) {
        if (curso != null && !this.cursos.contains(curso)) {
            cursos.add(curso);
        }
    }

    public Profesor buscarProfesorPorId(String id) {
        for (Profesor profesor : profesores) {
            if (profesor.getId().equals(id)) {
                return profesor;
            }
        }
        System.out.println("EEROR. id incorrecto");
        return null;
    }

    public Curso buscarCursoPorCodigo(String codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodigo().equals(codigo)) {
                return curso;
            }
        }
        System.out.println("ERROR. codigo incorrecto");
        return null;
    }

    public void asignarProfesorACurso(String codigoCurso, String idProfesor) {
        Curso curso = buscarCursoPorCodigo(codigoCurso);
        Profesor profe = buscarProfesorPorId(idProfesor);
        if (curso != null && profe != null) {
            curso.setProfesor(profe);
        } else {
            System.out.println("Profesor o curso no encontrado.");
        }
    }

    public void eliminarCurso(String codigo) {
        Curso cursoAEliminar = buscarCursoPorCodigo(codigo);
        if (cursoAEliminar != null ) {
            cursoAEliminar.setProfesor(null);
            boolean eliminado = cursos.remove(cursoAEliminar);
            if (eliminado) {
                System.out.println("Curso eliminado " + cursoAEliminar.getNombre());
            } else {
                System.out.println("Curso no encontrado");
            }
        }
    }

    public void eliminarProfesor(String id) {
        Profesor profesorAEliminar = buscarProfesorPorId(id);
        if (profesorAEliminar != null) {
            for (Curso curso : profesorAEliminar.getCursos()) {
                curso.setProfesor(null);
                System.out.println("Profesor eliminado " + profesorAEliminar.getNombre());
            }
            profesores.remove(profesorAEliminar);
        }
    }

}

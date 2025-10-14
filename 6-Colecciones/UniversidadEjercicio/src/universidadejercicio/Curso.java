package universidadejercicio;

public class Curso {

    private String codigo;
    private String nombre;
    private Profesor profesor;

    public Curso(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public Profesor getProfesor() {
        return profesor;
    }

    public void setProfesor(Profesor profesor) {
        if (this.profesor == profesor) {
            return;
        }
        if (this.profesor != null) {
            this.profesor.eliminarCurso(this);
        }
        this.profesor = profesor;
        if (profesor != null && !profesor.getCursos().contains(this)) {
            profesor.agregarCurso(this);
        }
    }

    public void mostrarInfo() {
        System.out.println("-------------------------------------");
        System.out.println("---INFORMACIÓN DEL CURSO---");
        System.out.println("Codigo del curso: " + this.codigo);
        System.out.println("Nombre del curso: " + this.nombre);
        if (this.profesor != null) {
            System.out.println("Profesor: " + this.profesor.getNombre()
                    + " (id: " + this.profesor.getId() + " \nEspecialidad: " + this.profesor.getEspecialidad());
        } else {
            System.out.println("Profesor: No asignado");
        }

    }

}

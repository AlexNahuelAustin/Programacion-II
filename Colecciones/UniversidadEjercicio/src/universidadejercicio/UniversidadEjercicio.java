package universidadejercicio;

public class UniversidadEjercicio {

    public static void main(String[] args) {

        // Creamos la universidad
        Universidad universidad = new Universidad("Universidad Nacional de Cordoba");

        //Creamos los profesores
        Profesor profe1 = new Profesor("PUNC0001", "Alex Austin", "Matematico");
        Profesor profe2 = new Profesor("PUNC0002", "Matias Carrizo", "Medico cirujano Cardiovascular");
        Profesor profe3 = new Profesor("PUNC0003", "Joaquin Levithon", "Medico Clinico");

        // Creamos los cursos
        Curso curso1 = new Curso("FAT1", "Matematicas I");
        Curso curso2 = new Curso("FIS-M", "Fisiologia");
        Curso curso3 = new Curso("ANA-K", "Anatomia");
        Curso curso4 = new Curso("ANA-M", "Anatomia");
        Curso curso5 = new Curso("FAT7", "Fisica I");

        // Agregamos los profesores y los cursos
        universidad.agregarProfesor(profe1);
        universidad.agregarProfesor(profe2);
        universidad.agregarProfesor(profe3);

        universidad.agregarCurso(curso1);
        universidad.agregarCurso(curso2);
        universidad.agregarCurso(curso3);
        universidad.agregarCurso(curso4);
        universidad.agregarCurso(curso5);

        universidad.asignarProfesorACurso("FAT1", "PUNC0001");
        universidad.asignarProfesorACurso("FIS-M", "PUNC0002");
        universidad.asignarProfesorACurso("ANA-K", "PUNC0002");
        universidad.asignarProfesorACurso("ANA-M", "PUNC0003");
        universidad.asignarProfesorACurso("FAT7", "PUNC0003");

        // mostramos por consola la informacion de la universidad
        universidad.mostrarInfo();
        universidad.listarProfesores();
        universidad.listarCursos();

        // Mostramos por consola el curso y profesor en especificos
        Curso cursoEncontrado = universidad.buscarCursoPorCodigo("FAT7");
        if (cursoEncontrado != null) {
            System.out.println("--- RESULTADO DE LA BÚSQUEDA ---");
            cursoEncontrado.mostrarInfo();
        } else {
            System.out.println("No se pudo encontrar el curso con código ");
        }

        Profesor profesorEncontrado = universidad.buscarProfesorPorId("PUNC0003");
        if (profesorEncontrado != null) {
            System.out.println("--- RESULTADO DE LA BÚSQUEDA ---");
            profesorEncontrado.mostrarInfo();
        } else {
            System.out.println("No se pudo encontrar el curso con código ");
        }
        // Ahora eliminamos un profesor y un curso
        universidad.eliminarCurso("FIS-M");
        universidad.eliminarProfesor("PUNC0003");
        
        // mostramos nuevamente la informacion de la universidad
        universidad.mostrarInfo();
    }

}

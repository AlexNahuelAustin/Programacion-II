package empresa.pkg3.ejercicio;

public class EmpleadoPlanta extends Empleado {

    private double sueldo;
    private int extraPorAñoDeAntiguedad;
    public static final double AUMENTO_POR_ANTIGUEDAD = 0.09;

    public EmpleadoPlanta(String id, String nombre, String apellido, double sueldo, int extraPorAñoDeAntiguedad) {
        super(id, nombre, apellido);
        this.sueldo = sueldo;
        this.extraPorAñoDeAntiguedad = extraPorAñoDeAntiguedad;
    }

    @Override
    public double calcularSueldo() {
        return sueldo + (sueldo * AUMENTO_POR_ANTIGUEDAD * extraPorAñoDeAntiguedad);
    }

    public void mostrarInfo() {
        System.out.println("---EMPLEADO DE PLANTA PERMANENTE--- ");
        System.out.println("ID: " + super.getId());
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Apellido: " + super.getApellido());
        System.out.println("Sueldo: " + this.calcularSueldo());
    }

}

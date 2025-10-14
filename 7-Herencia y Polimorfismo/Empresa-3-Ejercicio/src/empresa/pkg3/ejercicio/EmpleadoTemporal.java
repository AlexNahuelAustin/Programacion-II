package empresa.pkg3.ejercicio;

public class EmpleadoTemporal extends Empleado {

    private double sueldoPorContrato;

    public EmpleadoTemporal(String id, String nombre, String apellido, double sueldoPorContrato) {
        super(id, nombre, apellido);
        this.sueldoPorContrato = sueldoPorContrato;
    }

    @Override
    public double calcularSueldo() {
        return sueldoPorContrato;
    }

    public void mostrarInfo() {
        System.out.println("---EMPLEADO POR CONTRATO--- ");
        System.out.println("ID: " + super.getId());
        System.out.println("Nombre: " + super.getNombre());
        System.out.println("Apellido: " + super.getApellido());
        System.out.println("Sueldo: " + this.calcularSueldo());
    }
}

package empresa.pkg3.ejercicio;

import java.util.ArrayList;
import java.util.List;

public class Principal {

    public static void main(String[] args) {
        // Creamos la lista de empleados
        List<Empleado> empleados = new ArrayList<>();

        // Agregamos los empleados
        empleados.add(new EmpleadoPlanta("001", "Ana", "García", 48903, 5));
        empleados.add(new EmpleadoTemporal("T101", "Luis", "Martínez", 30000));
        empleados.add(new EmpleadoPlanta("003", "Maria", "Lopez", 60000, 2));
        empleados.add(new EmpleadoPlanta("004", "Carlos", "Diaz", 55000.5, 3));

        // Mostramos por consola
        mostrarInfo(empleados);

    }

    public static void mostrarInfo(List<Empleado> listaDeEmpleados) {
        for (Empleado empleado : listaDeEmpleados) {
            if (empleado instanceof EmpleadoPlanta) {
                ((EmpleadoPlanta) empleado).mostrarInfo(); // ← Corrección aquí
            } else if (empleado instanceof EmpleadoTemporal) {
                ((EmpleadoTemporal) empleado).mostrarInfo();
            }
            System.out.println("-----------------------------");
        }
    }

}

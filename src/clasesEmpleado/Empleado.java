package clasesEmpleado;
import javax.swing.JOptionPane;

import clases.Persona;

public class Empleado extends Persona {
    private String codigoDeEmpleado;
    private int numeroDeHorasExtras;
    private String fechaDeIngreso;
    private String area;
    private String cargo;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        codigoDeEmpleado = JOptionPane.showInputDialog("Ingrese el codigo del empleado");
        while (true) {
            try {
                numeroDeHorasExtras = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de horas extras"));
                break;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor ingrese un número para las horas extras.");
            }
        }
        fechaDeIngreso = JOptionPane.showInputDialog("Ingrese la fecha de ingreso (dd/mm/aaaa)");
        area = JOptionPane.showInputDialog("Ingrese el area");
        cargo = JOptionPane.showInputDialog("Ingrese el cargo");
    }

    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos = "Codigo De Empleado: " + codigoDeEmpleado + "\n";
        datos += "Numero De Horas Extras: " + numeroDeHorasExtras + "\n";
        datos += "Fecha De Ingreso: " + fechaDeIngreso + "\n";
        datos += "Area: " + area + "\n";
        datos += "Cargo: " + cargo + "\n";
        System.out.println(datos);
    }
}
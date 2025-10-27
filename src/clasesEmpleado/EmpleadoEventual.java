package clasesEmpleado;
import javax.swing.JOptionPane;

public class EmpleadoEventual extends Empleado {
    private double honorariosPorHora;
    private String fechaTerminoContrato;

    @Override
    public void registrarDatos() {
        super.registrarDatos();

        honorariosPorHora = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el salario Mensual"));
        fechaTerminoContrato = JOptionPane.showInputDialog("Ingrese fecha nacimiento (dd/mm/aaaa)");
    }

    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);
        datos = "Honorarios por Hora: " + honorariosPorHora + "\n";
        datos += "Fecha Termino del Contrato: " + fechaTerminoContrato + "\n";
        System.out.println(datos);
    }
}
package clasesEmpleado;
import javax.swing.JOptionPane;

public class EmpleadoPlanilla extends Empleado {

    private double salarioMensual;
    private double porcentajeAdicionalPorHoraExtra;

    @Override
    public void registrarDatos() {
        super.registrarDatos();
        salarioMensual = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el salario Mensual"));
        porcentajeAdicionalPorHoraExtra = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el Porcentaje Adicional por Hora Extra"));
    }

    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos = "Salario Mensual: " + salarioMensual + "\n";
        datos += "Porcentaje Adicional Por Hora Extra: " + porcentajeAdicionalPorHoraExtra + "\n";

        System.out.println(datos);
    }
}

package clases;
import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Paciente extends Persona {
    private int numeroHistoriaClínica;
    private String sexo;
    private String grupoSanguineo;
    private ArrayList<String> listaMedicamentosAlergico;

    @Override
    public void registrarDatos() {

        super.registrarDatos();

        listaMedicamentosAlergico = new ArrayList<String>();

        while (true) {
            try {
                numeroHistoriaClínica = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de la historia clinica"));
                break;
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Entrada inválida. Por favor ingrese un número para la historia clínica.");
            }
        }
        sexo = JOptionPane.showInputDialog("Ingrese el sexo");
        grupoSanguineo = JOptionPane.showInputDialog("Ingrese el grupo sanguineo");

        String pregunta = JOptionPane.showInputDialog("¿Es alergico a algun medicamento? ingrese si o no");

        if (pregunta.equalsIgnoreCase("si")) {
            String medicamento = "";
            String continuar = "";
            do {
                medicamento = JOptionPane.showInputDialog("Ingrese el nombre del medicamento al que es alergico");
                listaMedicamentosAlergico.add(medicamento);

                continuar = JOptionPane.showInputDialog("Ingrese si, si desea continuar");

            } while (continuar.equalsIgnoreCase("si"));
        }
    }

    public void imprimirDatosPersona(String datos) {
        super.imprimirDatosPersona(datos);

        datos = "Numero Historia Clinica: " + numeroHistoriaClínica + "\n";
        datos += "Sexo: " + sexo + "\n";
        datos += "Grupo Sanguineo: " + grupoSanguineo + "\n";

        if (listaMedicamentosAlergico.size() > 0) {
            datos += "Lista de Medicamentos a los que es Alergico\n";
            for (int i = 0; i < listaMedicamentosAlergico.size(); i++) {
                datos += "\t" + listaMedicamentosAlergico.get(i) + "\n";
            }
        } else {
            datos += "El paciente, no es alergico a ningún medicamento";
        }
        System.out.println(datos);
    }
}
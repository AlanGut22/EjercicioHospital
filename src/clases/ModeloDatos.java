package clases;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import clasesEmpleado.EmpleadoEventual;
import clasesEmpleado.EmpleadoPlanilla;
import clasesEmpleado.Medico;

public class ModeloDatos {

    HashMap<String, Paciente> pacientesMap;
    HashMap<String, EmpleadoPlanilla> empleadosPlanillaMap;
    HashMap<String, EmpleadoEventual> empleadosEventualMap;
    HashMap<String, Medico> medicosMap;
    ArrayList<CitaMedica> citasList;

    public ModeloDatos() {
        pacientesMap = new HashMap<String, Paciente>();
        empleadosPlanillaMap = new HashMap<String, EmpleadoPlanilla>();
        medicosMap = new HashMap<String, Medico>();
        empleadosEventualMap = new HashMap<String, EmpleadoEventual>();
        citasList = new ArrayList<CitaMedica>();
    }

    public void registrarPersona(Paciente miPaciente) {

        String key = miPaciente.getNumeroDeDNT();

        if (pacientesMap.containsKey(key) || empleadosPlanillaMap.containsKey(key) || empleadosEventualMap.containsKey(key) || medicosMap.containsKey(key)) {
            System.out.println("No se pudo registrar el paciente. Ya existe una persona registrada con el documento: " + key);
            return;
        }
        pacientesMap.put(key, miPaciente);
        System.out.println("Se ha registrado el paciente " + miPaciente.getNombre() + " Satisfactoriamente");
    }

    public void registrarPersona(EmpleadoPlanilla miEmpPlanilla) {

        String key = miEmpPlanilla.getNumeroDeDNT();

        if (pacientesMap.containsKey(key) || empleadosPlanillaMap.containsKey(key) || empleadosEventualMap.containsKey(key) || medicosMap.containsKey(key)) {
            System.out.println("No se pudo registrar el empleado por planilla. Ya existe una persona registrada con el documento: " + key);
            return;
        }
        empleadosPlanillaMap.put(key, miEmpPlanilla);
        System.out.println("Se ha registrado el empleado por planilla " + miEmpPlanilla.getNombre() + " Satisfactoriamente");
    }

    public void registrarPersona(EmpleadoEventual miEmpEventual) {

        String key = miEmpEventual.getNumeroDeDNT();

        if (pacientesMap.containsKey(key) || empleadosPlanillaMap.containsKey(key) || empleadosEventualMap.containsKey(key) || medicosMap.containsKey(key)) {
            System.out.println("No se pudo registrar el empleado eventual. Ya existe una persona registrada con el documento: " + key);
            return;
        }
        empleadosEventualMap.put(key, miEmpEventual);
        System.out.println("Se ha registrado el empleado eventual " + miEmpEventual.getNombre() + " Satisfactoriamente");
    }

    public void registrarPersona(Medico miMedico) {

        String key = miMedico.getNumeroDeDNT();

        if (pacientesMap.containsKey(key) || empleadosPlanillaMap.containsKey(key) || empleadosEventualMap.containsKey(key) || medicosMap.containsKey(key)) {
            System.out.println("No se pudo registrar el medico. Ya existe una persona registrada con el documento: " + key);
            return;
        }
        medicosMap.put(key, miMedico);
        System.out.println("Se ha registrado el medico " + miMedico.getNombre() + " Satisfactoriamente");
    }

    public void imprimirPacientes() {

        String msj = "PACIENTES REGISTRADOS\n";

        if (pacientesMap.isEmpty()) {
            System.out.println("No existen pacientes registrados.");
            return;
        }
        Iterator<String> iterador = pacientesMap.keySet().iterator();
        while (iterador.hasNext()) {
            String clave = iterador.next();
            pacientesMap.get(clave).imprimirDatosPersona(msj);
        }
    }

    public void imprimirEmpleadosEventuales() {

        String msj = "EMPLEADOS EVENTUALES REGISTRADOS\n";

        if (empleadosEventualMap.isEmpty()) {
            System.out.println("No existen empleados eventuales registrados.");
            return;
        }
        for (String clave : empleadosEventualMap.keySet()) {
            empleadosEventualMap.get(clave).imprimirDatosPersona(msj);
        }
    }

    public void imprimirEmpleadosPorPlanilla() {

        String msj = "EMPLEADOS POR PLANILLA REGISTRADOS\n";

        if (empleadosPlanillaMap.isEmpty() && medicosMap.isEmpty()) {
            System.out.println("No existen empleados por planilla registrados.");
            return;
        }

        if (!empleadosPlanillaMap.isEmpty()) {
            for (EmpleadoPlanilla empleadoPlanilla : empleadosPlanillaMap.values()) {
                empleadoPlanilla.imprimirDatosPersona(msj);
            }
        } else {
            System.out.println("No hay empleados por planilla (pero pueden existir médicos registrados).");
        }

        if (!medicosMap.isEmpty()) {
            System.out.println("--- MEDICOS REGISTRADOS (también por planilla) ---\n"); 
            for (Medico medico : medicosMap.values()) {
                medico.imprimirDatosPersona("MEDICO (por planilla):\n");
            }
        }
    }

    public void imprimirMedicos() {
        String msj = "MEDICOS REGISTRADOS\n";
        if (medicosMap.isEmpty()) {
            System.out.println("No existen médicos registrados.");
            return;
        }
        for (Map.Entry<String, Medico> elemento : medicosMap.entrySet()) {
            elemento.getValue().imprimirDatosPersona(msj);
        }
    }

    public Medico consultarMedicoPorNombre(String nombreMedico) {

        for (Medico medico : medicosMap.values()) {

            if (medico.getNombre().equalsIgnoreCase(nombreMedico)) {
                return medico;
            }
        }

        return null;
    }

    public Paciente consultarPacientePorDocumento(String documentoPaciente) {
        Paciente miPaciente = null;

        if (pacientesMap.containsKey(documentoPaciente)) {
            miPaciente = pacientesMap.get(documentoPaciente);
        }

        // si el paciente existe le retorna, sine retorna null
        return miPaciente;
    }
    // MODIFICADO: métodos añadidos para consultar individualmente por documento
    public EmpleadoEventual consultarEmpleadoEventualPorDocumento(String documentoEmpleado) {
        if (empleadosEventualMap.containsKey(documentoEmpleado)) {
            return empleadosEventualMap.get(documentoEmpleado);
        }
        return null;
    }

    public EmpleadoPlanilla consultarEmpleadoPlanillaPorDocumento(String documentoEmpleado) {
        if (empleadosPlanillaMap.containsKey(documentoEmpleado)) {
            return empleadosPlanillaMap.get(documentoEmpleado);
        }
        return null;
    }

    public Medico consultarMedicoPorDocumento(String documentoMedico) {
        if (medicosMap.containsKey(documentoMedico)) {
            return medicosMap.get(documentoMedico);
        }
        return null;
    }


    public void registrarCitaMedica(CitaMedica miCita) {
        citasList.add(miCita);
        System.out.println("Se ha registrado la cita exitosamente\n");
        System.out.println(miCita.informacionCitaMedica());
    }

    public void imprimirCitasMedicasProgramadas() {
        String msj = "CITAS MEDICAS PROGRAMADAS\n";
        CitaMedica miCita = null;

        System.out.println(msj + "\n");

        if (citasList.size() > 0) {
            for (int i = 0; i < citasList.size(); i++) {
                miCita = citasList.get(i);
                System.out.println(miCita.informacionCitaMedica());
            }
        } else {
            System.out.println("No existen citas programadas");
        }
    }
}
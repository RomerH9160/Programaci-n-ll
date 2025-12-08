import java.io.*;
import java.util.ArrayList;
import java.util.List;
class Consultorio {

    private String consultas;  
    private String medicos;   
    
    public Consultorio() {
        this.consultas = "consultas.txt";
        this.medicos = "medicos.txt";
        inicializarArchivos();
    }

    private void inicializarArchivos() {
        try {
            
            new File(medicos).createNewFile();
            new File(consultas).createNewFile();
        } catch (IOException e) {
            System.err.println("Error al crear archivos: " + e.getMessage());
        }
    }


    public void altaMedico(Medico medico) {
        try (FileWriter fw = new FileWriter(medicos, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(medico.toCSV());
            System.out.println("Médico dado de alta: " + medico.getNombreMed() + " " + medico.getApellidoMed());
        } catch (IOException e) {
            System.err.println("Error en alta de médico: " + e.getMessage());
        }
    }

    public void altaConsulta(Consulta consulta) {
        try (FileWriter fw = new FileWriter(consultas, true);
             BufferedWriter bw = new BufferedWriter(fw);
             PrintWriter out = new PrintWriter(bw)) {
            out.println(consulta.toCSV());
            System.out.println("Consulta dada de alta para: " + consulta.getNombrePaciente() + " " + consulta.getApellidoPaciente());
        } catch (IOException e) {
            System.err.println("Error en alta de consulta: " + e.getMessage());
        }
    }

    public void bajaMedicoYConsultas(String nombreX, String apellidoY) {

        List<Medico> listaMedicos = leerMedicos();
        List<Medico> nuevosMedicos = new ArrayList<>();

        Medico medicoAEliminar = null;
        for (Medico medico : listaMedicos) {
            if (medico.getNombreMed().equalsIgnoreCase(nombreX) && 
                medico.getApellidoMed().equalsIgnoreCase(apellidoY)) {
                medicoAEliminar = medico;
                System.out.println("Médico encontrado para baja: " + nombreX + " " + apellidoY);
            } else {
                nuevosMedicos.add(medico);
            }
        }
        
        if (medicoAEliminar != null) {

            guardarListaMedicos(nuevosMedicos);

            bajaConsultasDeMedico(medicoAEliminar.getIdMed());
            
            System.out.println("Baja completada para médico: " + nombreX + " " + apellidoY);
        } else {
            System.out.println("Médico no encontrado: " + nombreX + " " + apellidoY);
        }
    }

    private void bajaConsultasDeMedico(int idMedico) {
        List<Consulta> listaConsultas = leerConsultas();
        List<Consulta> nuevasConsultas = new ArrayList<>();
        int eliminadas = 0;
        
        for (Consulta consulta : listaConsultas) {
            if (consulta.getIdMed() != idMedico) {
                nuevasConsultas.add(consulta);
            } else {
                eliminadas++;
            }
        }
        
        guardarListaConsultas(nuevasConsultas);
        System.out.println("Consultas eliminadas: " + eliminadas);
    }
    public void cambiarDiaConsultasFestivas(int nuevoDia) {
        List<Consulta> listaConsultas = leerConsultas();
        boolean huboCambios = false;
        
        for (Consulta consulta : listaConsultas) {
            if (consulta.esFestiva()) {
                System.out.println("Cambiando consulta festiva de " + consulta.getDia() + " a " + nuevoDia + 
                                 " para " + consulta.getNombrePaciente());
                consulta.setDia(nuevoDia);
                huboCambios = true;
            }
        }
        
        if (huboCambios) {
            guardarListaConsultas(listaConsultas);
            System.out.println("Cambios aplicados a consultas festivas");
        } else {
            System.out.println("No se encontraron consultas festivas");
        }
    }

    public void mostrarPacientesCumpleaños(int dia, String mes) {
        List<Consulta> listaConsultas = leerConsultas();
        boolean encontrados = false;
        
        System.out.println("PACIENTES ATENDIDOS EL " + dia + " DE " + mes.toUpperCase() );
        
        for (Consulta consulta : listaConsultas) {
            if (consulta.getDia() == dia && consulta.getMes().equalsIgnoreCase(mes)) {
                System.out.println("- " + consulta.getNombrePaciente() + " " + consulta.getApellidoPaciente() +
                                 " (CI: " + consulta.getCi() + ") - Dr. ID: " + consulta.getIdMed());
                encontrados = true;
            }
        }
        
        if (!encontrados) {
            System.out.println("No hay pacientes atendidos en esta fecha");
        }
    }
    
    private List<Medico> leerMedicos() {
        List<Medico> listaMedicos = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(medicos))) {
            String linea;
            while ((linea = br.readLine()) != null && !linea.trim().isEmpty()) {
                listaMedicos.add(Medico.fromCSV(linea));
            }
        } catch (IOException e) {
            System.err.println("Error al leer médicos: " + e.getMessage());
        }
        return listaMedicos;
    }

    private void guardarListaMedicos(List<Medico> listaMedicos) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(medicos))) {
            for (Medico medico : listaMedicos) {
                pw.println(medico.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar médicos: " + e.getMessage());
        }
    }

    private List<Consulta> leerConsultas() {
        List<Consulta> listaConsultas = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(consultas))) {
            String linea;
            while ((linea = br.readLine()) != null && !linea.trim().isEmpty()) {
                listaConsultas.add(Consulta.fromCSV(linea));
            }
        } catch (IOException e) {
            System.err.println("Error al leer consultas: " + e.getMessage());
        }
        return listaConsultas;
    }

    private void guardarListaConsultas(List<Consulta> listaConsultas) {
        try (PrintWriter pw = new PrintWriter(new FileWriter(consultas))) {
            for (Consulta consulta : listaConsultas) {
                pw.println(consulta.toCSV());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar consultas: " + e.getMessage());
        }
    }
 
    public void mostrarMedicos() {
        List<Medico> listaMedicos = leerMedicos();
        System.out.println("\nLISTADO DE MÉDICOS");
        if (listaMedicos.isEmpty()) {
            System.out.println("No hay médicos registrados");
        } else {
            for (Medico medico : listaMedicos) {
                System.out.println("ID: " + medico.getIdMed() +
                                 medico.getNombreMed() + " " + medico.getApellidoMed() +
                                 "Exp:" + medico.getAniosExperiencia() + " años");
            }
        }
        System.out.println("Total: " + listaMedicos.size() + " médico(s)");
    }
    
    public void mostrarConsultas() {
        List<Consulta> listaConsultas = leerConsultas();
        System.out.println("\nLISTADO DE CONSULTAS");
        if (listaConsultas.isEmpty()) {
            System.out.println("No hay consultas registradas");
        } else {
            for (Consulta consulta : listaConsultas) {
                System.out.println("CI: " + consulta.getCi() +
                                 consulta.getNombrePaciente() + " " + consulta.getApellidoPaciente() +
                                 " Dr. ID: " + consulta.getIdMed() + 
                                 " Fecha: " + consulta.getDia() + 
                                 consulta.getMes() + consulta.getAnio() +
                                 (consulta.esFestiva() ? " [FESTIVO]" : ""));
            }
        }
        System.out.println("Total: " + listaConsultas.size() + " consulta(s)");
    }
}
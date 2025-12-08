
import java.io.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("ABC DE ARCHIVOS - CONSULTORIO MÉDICO \n");
        
        Consultorio consultorio = new Consultorio();

        System.out.println("ALTAS:");

        System.out.println("ALTAS DE MÉDICOS:");
        consultorio.altaMedico(new Medico(1, "Juan", "Perez", 10));
        consultorio.altaMedico(new Medico(2, "Maria", "Gomez", 5));
        consultorio.altaMedico(new Medico(3, "Carlos", "Lopez", 8));

        System.out.println("ALTAS DE CONSULTAS:");
        consultorio.altaConsulta(new Consulta(1001, "Ana", "Rojas", 1, 10, "Enero", 2024));
        consultorio.altaConsulta(new Consulta(1002, "Luis", "Mendez", 1, 15, "Febrero", 2024));
        consultorio.altaConsulta(new Consulta(1003, "Elena", "Vargas", 2, 20, "Marzo", 2024));
        consultorio.altaConsulta(new Consulta(1004, "Pedro", "Castro", 2, 25, "Abril", 2024));
        consultorio.altaConsulta(new Consulta(1005, "Sofia", "Ruiz", 3, 5, "Mayo", 2024));
        consultorio.altaConsulta(new Consulta(1006, "Miguel", "Diaz", 3, 10, "Junio", 2024));

        consultorio.altaConsulta(new Consulta(1007, "Laura", "Torres", 1, 25, "Diciembre", 2024));
        consultorio.altaConsulta(new Consulta(1008, "Jorge", "Silva", 2, 1, "Enero", 2024));
        consultorio.altaConsulta(new Consulta(1009, "Carmen", "Nunez", 3, 1, "Enero", 2024)); 

        consultorio.mostrarMedicos();
        consultorio.mostrarConsultas();

        System.out.println("BAJAS:");
        
        System.out.println("BAJA DE MÉDICO 'Juan Perez' Y SUS CONSULTAS:");
        consultorio.bajaMedicoYConsultas("Juan", "Perez");

        consultorio.mostrarMedicos();
        consultorio.mostrarConsultas();

        System.out.println("CAMBIOS");
        consultorio.mostrarConsultas();
        System.out.println("Aplicando cambio:");
        consultorio.cambiarDiaConsultasFestivas(28);      
        System.out.println("Consultas después del cambio:");
        consultorio.mostrarConsultas();    
        System.out.println("PACIENTES EN DÍA DE CUMPLEAÑOS:");
        consultorio.mostrarPacientesCumpleaños(10, "Enero");       
        System.out.println("PACIENTES EN DÍA MODIFICADO:");
        consultorio.mostrarPacientesCumpleaños(28, "Diciembre");    
        
    }
}
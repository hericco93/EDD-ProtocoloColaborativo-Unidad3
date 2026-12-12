package datos;

import modelo.Cliente;
import modelo.PrioridadTurno;
import servicio.GestorCentroServicios;

public class CargadorDatosPrueba {

    public static void cargarDatosIniciales(GestorCentroServicios gestor) {
        gestor.registrarTipoServicio("Atencion al Cliente");
        gestor.registrarTipoServicio("Caja y Pagos");
        gestor.registrarTipoServicio("Soporte Tecnico");
        gestor.registrarTipoServicio("Radicacion de Documentos");
        gestor.registrarTipoServicio("Asesoria Comercial");
        gestor.registrarTipoServicio("Entrega de Productos");

        Cliente clienteRecurrente = new Cliente("1047412345", "Carlos Mendoza", "3004567890");

        gestor.registrarTurno("T-015", new Cliente("73198456", "Laura Gómez", "3102345678"),
                "CAJA Y PAGOS", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-003", new Cliente("45678912", "Andrés Martínez", "3159876543"),
                "SOPORTE TECNICO", PrioridadTurno.PRIORITARIO);
        gestor.registrarTurno("T-010", clienteRecurrente,
                "RADICACION DE DOCUMENTOS", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-001", new Cliente("1002345678", "María Fernanda Ruiz", "3017654321"),
                "ATENCION AL CLIENTE", PrioridadTurno.PREFERENCIAL);
        gestor.registrarTurno("T-008", new Cliente("9087654", "Jorge Luis Pérez", "3123456789"),
                "ASESORIA COMERCIAL", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-012", new Cliente("1143398765", "Valeria Torres", "3209871234"),
                "ENTREGA DE PRODUCTOS", PrioridadTurno.URGENTE);
        gestor.registrarTurno("T-005", new Cliente("33123456", "Beatriz Elena Castro", "3145678901"),
                "CAJA Y PAGOS", PrioridadTurno.PREFERENCIAL);
        gestor.registrarTurnoHistoricoAtendido("T-002", new Cliente("73567890", "Ricardo Morales", "3041234567"),
                "SOPORTE TECNICO", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-014", clienteRecurrente,
                "ATENCION AL CLIENTE", PrioridadTurno.PRIORITARIO);
        gestor.registrarTurno("T-006", new Cliente("1047488990", "Camila Andrea Díaz", "3182345670"),
                "RADICACION DE DOCUMENTOS", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-009", new Cliente("8876543", "Hernán Darío Silva", "3118765432"),
                "ASESORIA COMERCIAL", PrioridadTurno.URGENTE);
        gestor.registrarTurno("T-004", new Cliente("45123987", "Sofía Vergara Pino", "3165432198"),
                "ENTREGA DE PRODUCTOS", PrioridadTurno.NORMAL);
        gestor.registrarTurno("T-011", new Cliente("1050987654", "Daniela Rojas", "3026789012"),
                "CAJA Y PAGOS", PrioridadTurno.PREFERENCIAL);
        gestor.registrarTurnoHistoricoAtendido("T-007", new Cliente("73001122", "Óscar Iván Navarro", "3198765430"),
                "ATENCION AL CLIENTE", PrioridadTurno.PRIORITARIO);
        gestor.registrarTurno("T-013", new Cliente("1128456789", "Natalia Ortiz", "3054321098"),
                "SOPORTE TECNICO", PrioridadTurno.NORMAL);
    }
}
import datos.CargadorDatosPrueba;
import modelo.Cliente;
import modelo.PrioridadTurno;
import modelo.Turno;
import servicio.GestorCentroServicios;

import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final GestorCentroServicios gestor = new GestorCentroServicios();

    public static void main(String[] args) {
        CargadorDatosPrueba.cargarDatosIniciales(gestor);
        System.out.println("=================================================================");
        System.out.println("  SISTEMA DE ATENCIÓN EN CENTRO DE SERVICIOS (JCF - UNIDAD III)");
        System.out.println("  Datos iniciales cargados: 15 turnos y 6 servicios únicos.");
        System.out.println("=================================================================");

        int opcion;
        do {
            mostrarMenu();
            opcion = leerEntero("Seleccione una opción: ");
            System.out.println();

            try {
                switch (opcion) {
                    case 1: opcionRegistrarTurno(); break;
                    case 2: opcionListarHistorialTurnos(); break;
                    case 3: opcionBuscarTurnoPorCodigo(); break;
                    case 4: opcionRegistrarTipoServicio(); break;
                    case 5: opcionListarTiposServicio(); break;
                    case 6: opcionListarTurnosOrdenados(); break;
                    case 7: opcionConsultarProximoPrioritario(); break;
                    case 8: opcionAtenderSiguienteTurno(); break;
                    case 9: opcionModificarTurno(); break;
                    case 10: opcionEliminarTurno(); break;
                    case 11: System.out.println(gestor.obtenerResumenColecciones()); break;
                    case 0: System.out.println("Cerrando el Sistema de Atención en Centro de Servicios. ¡Hasta pronto!"); break;
                    default: System.out.println("Opción no válida. Intente nuevamente.");
                }
            } catch (IllegalArgumentException e) {
                System.out.println("[VALIDACIÓN]: " + e.getMessage());
            } catch (Exception e) {
                System.out.println("[ERROR INESPERADO]: " + e.getMessage());
            }

        } while (opcion != 0);
    }

    private static void mostrarMenu() {
        System.out.println("\n-----------------------------------------------------------------");
        System.out.println("MENÚ PRINCIPAL - CENTRO DE SERVICIOS");
        System.out.println("1.  Registrar nuevo turno de atención");
        System.out.println("2.  Listar todos los turnos registrados (Orden de llegada - ArrayList)");
        System.out.println("3.  Buscar turno por código único (HashMap)");
        System.out.println("4.  Registrar nuevo tipo de servicio (Control duplicados - HashSet)");
        System.out.println("5.  Consultar tipos de servicio disponibles (HashSet)");
        System.out.println("6.  Listar turnos ordenados por código (TreeSet / Comparable)");
        System.out.println("7.  Consultar próximo turno prioritario en espera (PriorityQueue)");
        System.out.println("8.  Atender siguiente turno según prioridad (PriorityQueue)");
        System.out.println("9.  Modificar turno existente (Prioridad, Servicio o Código)");
        System.out.println("10. Eliminar turno del sistema (Sincronización total)");
        System.out.println("11. Mostrar resumen y estado de las colecciones");
        System.out.println("0.  Salir");
        System.out.println("-----------------------------------------------------------------");
    }

    private static void opcionRegistrarTurno() {
        System.out.println("--- REGISTRO DE NUEVO TURNO ---");
        System.out.print("Código del turno (ej. T-016): ");
        String codigo = scanner.nextLine();
        System.out.print("Documento del cliente: ");
        String documento = scanner.nextLine();
        System.out.print("Nombre completo del cliente: ");
        String nombre = scanner.nextLine();
        System.out.print("Teléfono del cliente: ");
        String telefono = scanner.nextLine();

        opcionListarTiposServicio();
        System.out.print("Ingrese el tipo de servicio exacto de la lista: ");
        String servicio = scanner.nextLine();

        System.out.println("Niveles de prioridad: 1. URGENTE | 2. PREFERENCIAL | 3. PRIORITARIO | 4. NORMAL");
        int nivelPrioridad = leerEntero("Seleccione prioridad (1-4): ");
        PrioridadTurno prioridad = PrioridadTurno.desdeOpcion(nivelPrioridad);

        Cliente cliente = new Cliente(documento, nombre, telefono);
        Turno turno = gestor.registrarTurno(codigo, cliente, servicio, prioridad);
        System.out.println("Turno registrado exitosamente en todas las colecciones:\n" + turno);
    }

    private static void opcionListarHistorialTurnos() {
        System.out.println("--- HISTORIAL GENERAL DE TURNOS (ArrayList - Orden de registro) ---");
        List<Turno> lista = gestor.listarHistorialTurnos();
        if (lista.isEmpty()) {
            System.out.println("No hay turnos registrados.");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.printf("%2d. %s%n", (i + 1), lista.get(i));
        }
    }

    private static void opcionBuscarTurnoPorCodigo() {
        System.out.print("Ingrese el código del turno a buscar (ej. T-004): ");
        String codigo = scanner.nextLine();
        Turno encontrado = gestor.buscarTurnoPorCodigo(codigo);
        if (encontrado != null) {
            System.out.println("Turno localizado mediante HashMap:\n" + encontrado);
        } else {
            System.out.println("No existe ningún turno registrado con el código '" + codigo.trim().toUpperCase() + "'.");
        }
    }

    private static void opcionRegistrarTipoServicio() {
        System.out.print("Ingrese el nombre del nuevo tipo de servicio: ");
        String servicio = scanner.nextLine();
        boolean agregado = gestor.registrarTipoServicio(servicio);
        if (agregado) {
            System.out.println("Servicio '" + servicio.trim().toUpperCase() + "' agregado correctamente al HashSet.");
        } else {
            System.out.println("[DUPLICADO EVITADO]: El servicio '" + servicio.trim().toUpperCase()
                    + "' ya existe en el HashSet y no fue duplicado.");
        }
    }

    private static void opcionListarTiposServicio() {
        System.out.println("--- CATÁLOGO DE SERVICIOS ÚNICOS (HashSet) ---");
        Set<String> servicios = gestor.obtenerTiposServicio();
        for (String s : servicios) {
            System.out.println("  • " + s);
        }
    }

    private static void opcionListarTurnosOrdenados() {
        System.out.println("--- TURNOS ORDENADOS POR CÓDIGO (TreeSet + Comparable) ---");
        Set<Turno> ordenados = gestor.listarTurnosOrdenadosPorCodigo();
        if (ordenados.isEmpty()) {
            System.out.println("No hay turnos registrados.");
            return;
        }
        for (Turno t : ordenados) {
            System.out.println("  " + t);
        }
    }

    private static void opcionConsultarProximoPrioritario() {
        Turno proximo = gestor.consultarProximoTurnoPrioritario();
        if (proximo != null) {
            System.out.println("Próximo turno en cola prioritaria (sin extraer):\n" + proximo);
        } else {
            System.out.println("No hay turnos pendientes en la sala de espera.");
        }
    }

    private static void opcionAtenderSiguienteTurno() {
        Turno atendido = gestor.atenderSiguienteTurno();
        if (atendido != null) {
            System.out.println("Atendiendo turno seleccionado por PriorityQueue:\n" + atendido);
            System.out.println("El estado fue actualizado a ATENDIDO y retirado de la cola de espera.");
        } else {
            System.out.println("No hay turnos pendientes para atender.");
        }
    }

    private static void opcionModificarTurno() {
        System.out.print("Ingrese el código del turno a modificar: ");
        String codigo = scanner.nextLine();
        Turno actual = gestor.buscarTurnoPorCodigo(codigo);
        if (actual == null) {
            System.out.println("No se encontró el turno con código: " + codigo.trim().toUpperCase());
            return;
        }
        System.out.println("Turno actual: " + actual);
        System.out.println("¿Qué desea modificar? 1. Prioridad | 2. Tipo de servicio | 3. Código del turno");
        int subOpcion = leerEntero("Seleccione opción (1-3): ");

        switch (subOpcion) {
            case 1:
                System.out.println("Nueva prioridad: 1. URGENTE | 2. PREFERENCIAL | 3. PRIORITARIO | 4. NORMAL");
                int p = leerEntero("Seleccione (1-4): ");
                gestor.modificarPrioridadTurno(codigo, PrioridadTurno.desdeOpcion(p));
                System.out.println("Prioridad actualizada y reordenada en PriorityQueue.");
                break;
            case 2:
                opcionListarTiposServicio();
                System.out.print("Nuevo tipo de servicio: ");
                String nuevoServ = scanner.nextLine();
                gestor.modificarServicioTurno(codigo, nuevoServ);
                System.out.println("Tipo de servicio actualizado correctamente.");
                break;
            case 3:
                System.out.print("Nuevo código único para el turno: ");
                String nuevoCod = scanner.nextLine();
                gestor.modificarCodigoTurno(codigo, nuevoCod);
                System.out.println("Código actualizado y sincronizado en HashMap y TreeSet.");
                break;
            default:
                System.out.println("Opción de modificación inválida.");
        }
    }

    private static void opcionEliminarTurno() {
        System.out.print("Ingrese el código del turno a eliminar definitivamente: ");
        String codigo = scanner.nextLine();
        boolean eliminado = gestor.eliminarTurno(codigo);
        if (eliminado) {
            System.out.println("Turno '" + codigo.trim().toUpperCase()
                    + "' eliminado de ArrayList, HashMap, TreeSet y PriorityQueue.");
        } else {
            System.out.println("No se encontró ningún turno con el código especificado.");
        }
    }

    private static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String entrada = scanner.nextLine().trim();
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número entero válido.");
            }
        }
    }
}
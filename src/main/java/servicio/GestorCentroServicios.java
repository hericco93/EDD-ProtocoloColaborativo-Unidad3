package servicio;

import comparadores.ComparadorPrioridadTurno;
import modelo.Cliente;
import modelo.EstadoTurno;
import modelo.PrioridadTurno;
import modelo.Turno;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

public class GestorCentroServicios {
    private final List<Turno> historialTurnos;
    private final Set<String> tiposServicio;
    private final Map<String, Turno> turnosPorCodigo;
    private final Set<Turno> turnosOrdenadosPorCodigo;
    private final Queue<Turno> colaPrioritaria;

    public GestorCentroServicios() {
        this.historialTurnos = new ArrayList<>();
        this.tiposServicio = new HashSet<>();
        this.turnosPorCodigo = new HashMap<>();
        this.turnosOrdenadosPorCodigo = new TreeSet<>();
        this.colaPrioritaria = new PriorityQueue<>(new ComparadorPrioridadTurno());
    }

    private String normalizar(String texto) {
        if (texto == null) return "";
        return texto.trim().toUpperCase(Locale.ROOT);
    }

    public boolean registrarTipoServicio(String nombreServicio) {
        String normalizado = normalizar(nombreServicio);
        if (normalizado.isEmpty()) {
            throw new IllegalArgumentException("El nombre del tipo de servicio no puede estar vacío.");
        }
        return tiposServicio.add(normalizado);
    }

    public Set<String> obtenerTiposServicio() {
        return Collections.unmodifiableSet(tiposServicio);
    }

    public boolean existeTipoServicio(String nombreServicio) {
        return tiposServicio.contains(normalizar(nombreServicio));
    }

    public Turno registrarTurno(String codigo, Cliente cliente, String tipoServicio, PrioridadTurno prioridad) {
        String codigoNorm = normalizar(codigo);
        String servicioNorm = normalizar(tipoServicio);

        if (codigoNorm.isEmpty()) {
            throw new IllegalArgumentException("El código del turno no puede estar vacío.");
        }
        if (turnosPorCodigo.containsKey(codigoNorm)) {
            throw new IllegalArgumentException("Ya existe un turno registrado con el código: " + codigoNorm);
        }
        if (!tiposServicio.contains(servicioNorm)) {
            throw new IllegalArgumentException("El tipo de servicio '" + servicioNorm + "' no está registrado en el catálogo.");
        }

        Turno nuevoTurno = new Turno(codigoNorm, cliente, servicioNorm, prioridad);
        historialTurnos.add(nuevoTurno);
        turnosPorCodigo.put(codigoNorm, nuevoTurno);
        turnosOrdenadosPorCodigo.add(nuevoTurno);
        colaPrioritaria.offer(nuevoTurno);
        return nuevoTurno;
    }

    public Turno registrarTurnoHistoricoAtendido(String codigo, Cliente cliente, String tipoServicio, PrioridadTurno prioridad) {
        Turno turno = registrarTurno(codigo, cliente, tipoServicio, prioridad);
        colaPrioritaria.remove(turno);
        turno.setEstado(EstadoTurno.ATENDIDO);
        return turno;
    }

    public Turno buscarTurnoPorCodigo(String codigo) {
        String codigoNorm = normalizar(codigo);
        if (codigoNorm.isEmpty()) return null;
        return turnosPorCodigo.get(codigoNorm);
    }

    public List<Turno> listarHistorialTurnos() {
        return Collections.unmodifiableList(historialTurnos);
    }

    public Set<Turno> listarTurnosOrdenadosPorCodigo() {
        return Collections.unmodifiableSet(turnosOrdenadosPorCodigo);
    }

    public Turno consultarProximoTurnoPrioritario() {
        return colaPrioritaria.peek();
    }

    public Turno atenderSiguienteTurno() {
        Turno siguiente = colaPrioritaria.poll();
        if (siguiente != null) {
            siguiente.setEstado(EstadoTurno.ATENDIDO);
        }
        return siguiente;
    }
}
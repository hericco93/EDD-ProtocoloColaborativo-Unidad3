package servicio;

import modelo.Cliente;
import modelo.PrioridadTurno;
import modelo.Turno;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

public class GestorCentroServicios {
    private final List<Turno> historialTurnos;

    public GestorCentroServicios() {
        this.historialTurnos = new ArrayList<>();
    }

    private String normalizar(String texto) {
        if (texto == null) return "";
        return texto.trim().toUpperCase(Locale.ROOT);
    }

    public Turno registrarTurno(String codigo, Cliente cliente, String tipoServicio, PrioridadTurno prioridad) {
        String codigoNorm = normalizar(codigo);
        String servicioNorm = normalizar(tipoServicio);

        if (codigoNorm.isEmpty()) {
            throw new IllegalArgumentException("El código del turno no puede estar vacío.");
        }

        Turno nuevoTurno = new Turno(codigoNorm, cliente, servicioNorm, prioridad);
        historialTurnos.add(nuevoTurno);
        return nuevoTurno;
    }

    public List<Turno> listarHistorialTurnos() {
        return Collections.unmodifiableList(historialTurnos);
    }
}
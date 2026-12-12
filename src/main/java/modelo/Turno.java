package modelo;

import java.util.Locale;
import java.util.Objects;

public class Turno implements Comparable<Turno> {
    private static long contadorConsecutivo = 0;

    private String codigo;
    private Cliente cliente;
    private String tipoServicio;
    private PrioridadTurno prioridad;
    private EstadoTurno estado;
    private final long ordenLlegada;

    public Turno(String codigo, Cliente cliente, String tipoServicio, PrioridadTurno prioridad) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del turno es obligatorio.");
        }
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente asociado al turno es obligatorio.");
        }
        if (tipoServicio == null || tipoServicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de servicio es obligatorio.");
        }
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad del turno es obligatoria.");
        }

        this.codigo = codigo.trim().toUpperCase(Locale.ROOT);
        this.cliente = cliente;
        this.tipoServicio = tipoServicio.trim().toUpperCase(Locale.ROOT);
        this.prioridad = prioridad;
        this.estado = EstadoTurno.PENDIENTE;
        this.ordenLlegada = ++contadorConsecutivo;
    }

    public String getCodigo() { return codigo; }

    public void setCodigo(String codigo) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El código del turno no puede estar vacío.");
        }
        this.codigo = codigo.trim().toUpperCase(Locale.ROOT);
    }

    public Cliente getCliente() { return cliente; }

    public void setCliente(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("El cliente no puede ser nulo.");
        }
        this.cliente = cliente;
    }

    public String getTipoServicio() { return tipoServicio; }

    public void setTipoServicio(String tipoServicio) {
        if (tipoServicio == null || tipoServicio.trim().isEmpty()) {
            throw new IllegalArgumentException("El tipo de servicio no puede estar vacío.");
        }
        this.tipoServicio = tipoServicio.trim().toUpperCase(Locale.ROOT);
    }

    public PrioridadTurno getPrioridad() { return prioridad; }

    public void setPrioridad(PrioridadTurno prioridad) {
        if (prioridad == null) {
            throw new IllegalArgumentException("La prioridad no puede ser nula.");
        }
        this.prioridad = prioridad;
    }

    public EstadoTurno getEstado() { return estado; }

    public void setEstado(EstadoTurno estado) {
        if (estado == null) {
            throw new IllegalArgumentException("El estado no puede ser nulo.");
        }
        this.estado = estado;
    }

    public long getOrdenLlegada() { return ordenLlegada; }

    @Override
    public int compareTo(Turno otro) {
        return this.codigo.compareTo(otro.codigo);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Turno turno = (Turno) o;
        return Objects.equals(codigo, turno.codigo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(codigo);
    }

    @Override
    public String toString() {
        return String.format("[%-6s] | Estado: %-9s | Prioridad: %-12s | Servicio: %-24s | Cliente: %s",
                codigo, estado, prioridad.getEtiqueta(), tipoServicio, cliente);
    }
}
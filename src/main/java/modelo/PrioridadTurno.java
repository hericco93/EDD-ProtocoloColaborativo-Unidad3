package modelo;

public enum PrioridadTurno {
    URGENTE(1, "Urgente"),
    PREFERENCIAL(2, "Preferencial"),
    PRIORITARIO(3, "Prioritario"),
    NORMAL(4, "Normal");

    private final int nivel;
    private final String etiqueta;

    PrioridadTurno(int nivel, String etiqueta) {
        this.nivel = nivel;
        this.etiqueta = etiqueta;
    }

    public int getNivel() { return nivel; }

    public String getEtiqueta() { return etiqueta; }

    public static PrioridadTurno desdeOpcion(int opcion) {
        switch (opcion) {
            case 1: return URGENTE;
            case 2: return PREFERENCIAL;
            case 3: return PRIORITARIO;
            case 4: return NORMAL;
            default: throw new IllegalArgumentException("Opción de prioridad inválida. Debe ser entre 1 y 4.");
        }
    }
}
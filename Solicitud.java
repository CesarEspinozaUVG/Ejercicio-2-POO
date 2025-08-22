import java.time.*;

public class Solicitud {
    private int id;
    private String encargado;
    private String nombreEvento;
    private String tipoEvento;
    private LocalDate fecha;
    private LocalTime horaInicio;
    private LocalTime horaFin;
    private int asistentes;
    private boolean requiereVIP;
    private boolean depositoPagado;
    private EstadoSolicitud estado = EstadoSolicitud.PENDIENTE;

    public Solicitud(int id, String encargado, String nombreEvento, String tipoEvento,
                     LocalDate fecha, LocalTime horaInicio, LocalTime horaFin,
                     int asistentes, boolean requiereVIP, boolean depositoPagado) {
        this.id = id;
        this.encargado = encargado;
        this.nombreEvento = nombreEvento;
        this.tipoEvento = tipoEvento;
        this.fecha = fecha;
        this.horaInicio = horaInicio;
        this.horaFin = horaFin;
        this.asistentes = asistentes;
        this.requiereVIP = requiereVIP;
        this.depositoPagado = depositoPagado;
    }

    public double duracionHoras() {
        return Duration.between(horaInicio, horaFin).toMinutes() / 60.0;
    }

    public int getId() { return id; }
    public String getEncargado() { return encargado; }
    public String getNombreEvento() { return nombreEvento; }
    public String getTipoEvento() { return tipoEvento; }
    public LocalDate getFecha() { return fecha; }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }
    public int getAsistentes() { return asistentes; }
    public boolean isRequiereVIP() { return requiereVIP; }
    public boolean isDepositoPagado() { return depositoPagado; }
    public EstadoSolicitud getEstado() { return estado; }
    public void setEstado(EstadoSolicitud estado) { this.estado = estado; }

    @Override
    public String toString() {
        return "Solicitud{id=" + id + ", evento='" + nombreEvento + "', fecha=" + fecha +
               ", " + horaInicio + "-" + horaFin + ", asistentes=" + asistentes +
               ", VIP=" + requiereVIP + ", deposito=" + depositoPagado + ", estado=" + estado + "}";
    }
}
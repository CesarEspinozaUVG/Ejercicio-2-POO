import java.time.*;

public class Reserva {
    private int id;
    private Solicitud solicitud;
    private Salon salon;
    private double montoEstimado;
    private EstadoReserva estado = EstadoReserva.CONFIRMADA;
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    private LocalTime horaInicio;
    private LocalTime horaFin;

    public Reserva(int id, Solicitud solicitud, Salon salon) {
        this.id = id;
        this.solicitud = solicitud;
        this.salon = salon;
        this.horaInicio = solicitud.getHoraInicio();
        this.horaFin = solicitud.getHoraFin();
        this.montoEstimado = calcularMonto();
    }

    public double calcularMonto() {
        double horas = solicitud.duracionHoras();
        return horas * salon.getCostoHora();
    }

    public int getId() { return id; }
    public Solicitud getSolicitud() { return solicitud; }
    public Salon getSalon() { return salon; }
    public double getMontoEstimado() { return montoEstimado; }
    public EstadoReserva getEstado() { return estado; }
    public void setEstado(EstadoReserva estado) { this.estado = estado; }
    public LocalDate getFecha() { return solicitud.getFecha(); }
    public LocalTime getHoraInicio() { return horaInicio; }
    public LocalTime getHoraFin() { return horaFin; }

    @Override
    public String toString() {
        return "Reserva{id=" + id + ", salon=" + salon.getNumero() + ", fecha=" + getFecha() +
               ", " + horaInicio + "-" + horaFin + ", monto=Q" + String.format("%.2f", montoEstimado) +
               ", estado=" + estado + "}";
    }
}
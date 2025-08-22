import java.time.*;
import java.util.Arrays;

public class Eventos {
    private Salon[] salones;
    private Solicitud[] solicitudes;
    private Reserva[] reservas;
    private Solicitud[] listaEspera;
    private int idxSalon=0, idxSolicitud=0, idxReserva=0, idxEspera=0;
    private final double MIN_HORAS = 1.0;

    public Eventos(int maxSalones, int maxSolicitudes, int maxReservas, int maxEspera){
        salones = new Salon[maxSalones];
        solicitudes = new Solicitud[maxSolicitudes];
        reservas = new Reserva[maxReservas];
        listaEspera = new Solicitud[maxEspera];
    }

    public void cargarSalonesIniciales(){
        agregarSalon(new Salon(101, TipoSalon.PEQUENO, 30, 150));
        agregarSalon(new Salon(201, TipoSalon.MEDIANO, 80, 300));
        agregarSalon(new Salon(301, TipoSalon.GRANDE, 200, 900));
        agregarSalon(new Salon(302, TipoSalon.GRANDE, 250, 1100));
    }
    private void agregarSalon(Salon s){ salones[idxSalon++] = s; }

    public int registrarSolicitud(Solicitud s){
        if (idxSolicitud >= solicitudes.length) throw new IllegalStateException("Capacidad de solicitudes llena");
        solicitudes[idxSolicitud] = s;
        return solicitudes[idxSolicitud++].getId();
    }

    public boolean asignarSalon(int idSolicitud){
        Solicitud sol = buscarSolicitud(idSolicitud);
        if(sol == null) return false;

        for(int i=0;i<idxSalon;i++){
            Salon sa = salones[i];
            if(verificarReglas(sa, sol) && !hayConflicto(sa, sol.getFecha(), sol.getHoraInicio(), sol.getHoraFin())){
                if (idxReserva >= reservas.length) throw new IllegalStateException("Capacidad de reservas llena");
                reservas[idxReserva] = new Reserva(idxReserva+1, sol, sa);
                idxReserva++;
                sol.setEstado(EstadoSolicitud.PENDIENTE); // o mantener estados solo en Reserva
                return true;
            }
        }
        if (idxEspera >= listaEspera.length) throw new IllegalStateException("Lista de espera llena");
        listaEspera[idxEspera++] = sol;
        sol.setEstado(EstadoSolicitud.ESPERA);
        return false;
    }

    private Solicitud buscarSolicitud(int id){
        for(int i=0;i<idxSolicitud;i++) if(solicitudes[i].getId()==id) return solicitudes[i];
        return null;
    }

    public boolean verificarReglas(Salon sa, Solicitud sol){
        if(sol.duracionHoras() < MIN_HORAS) return false;
        if(sol.getHoraInicio().compareTo(sol.getHoraFin()) >= 0) return false;
        if(sol.getAsistentes() > sa.getCapacidad()) return false;
        if(sa.getTipo()==TipoSalon.GRANDE && !sol.isRequiereVIP()) return false; // R1
        if(!sol.isDepositoPagado()) return false; // R4
        return true;
    }

    public boolean hayConflicto(Salon sa, LocalDate fecha, LocalTime ini, LocalTime fin){
        for(int i=0;i<idxReserva;i++){
            Reserva r = reservas[i];
            if(r.getSalon().getNumero()==sa.getNumero() && r.getFecha().equals(fecha)){
                LocalTime ri = r.getHoraInicio();
                LocalTime rf = r.getHoraFin();
                boolean solapa = !(fin.compareTo(ri) <= 0 || ini.compareTo(rf) >= 0);
                if (solapa) return true;
            }
        }
        return false;
    }

    public boolean cancelarReserva(int idReserva){
        for(int i=0;i<idxReserva;i++){
            if(reservas[i].getId()==idReserva && reservas[i].getEstado()==EstadoReserva.CONFIRMADA){
                reservas[i].setEstado(EstadoReserva.CANCELADA);
                return true;
            }
        }
        return false;
    }

    public void reintentarListaEspera(){
        int n = idxEspera;
        Solicitud[] pendientes = new Solicitud[n];
        System.arraycopy(listaEspera, 0, pendientes, 0, n);
        idxEspera = 0; // reiniciar lista
        for (Solicitud s : pendientes) {
            boolean ok = asignarSalon(s.getId());
            if (!ok) {
                listaEspera[idxEspera++] = s; // sigue en espera
            }
        }
    }

    public double ingresosPorMes(int anio, int mes){
        double total=0.0;
        for(int i=0;i<idxReserva;i++){
            Reserva r = reservas[i];
            if(r.getEstado()==EstadoReserva.CONFIRMADA &&
               r.getFecha().getYear()==anio && r.getFecha().getMonthValue()==mes){
                total += r.getMontoEstimado();
            }
        }
        return total;
    }

    public int conteoEventosPorMes(int anio, int mes){
        int c=0;
        for(int i=0;i<idxReserva;i++){
            Reserva r = reservas[i];
            if(r.getEstado()==EstadoReserva.CONFIRMADA &&
               r.getFecha().getYear()==anio && r.getFecha().getMonthValue()==mes){
                c++;
            }
        }
        return c;
    }

    public Salon[] buscarSalonesDisponibles(LocalDate f, LocalTime ini, LocalTime fin){
        Salon[] tmp = new Salon[idxSalon];
        int k=0;
        for(int i=0;i<idxSalon;i++){
            if(!hayConflicto(salones[i], f, ini, fin)) tmp[k++]=salones[i];
        }
        return Arrays.copyOf(tmp, k);
    }

    // Métodos de apoyo para listados
    public Reserva[] getReservas() {
        return Arrays.copyOf(reservas, idxReserva);
    }
    public Solicitud[] getSolicitudes() {
        return Arrays.copyOf(solicitudes, idxSolicitud);
    }
    public Solicitud[] getListaEspera() {
        return Arrays.copyOf(listaEspera, idxEspera);
    }
    public Salon[] getSalones() {
        return Arrays.copyOf(salones, idxSalon);
    }
}
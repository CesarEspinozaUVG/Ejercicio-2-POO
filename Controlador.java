import java.time.*;

public class Controlador {
    private final Eventos modelo;
    private final Vista vista;

    public Controlador(Eventos m, Vista v){ this.modelo=m; this.vista=v; }

    public void iniciar(){
        boolean run = true;
        while(run){
            try {
                switch(vista.mostrarMenu()){
                    case 1 -> crearSolicitud();
                    case 2 -> procesarAsignacion();
                    case 3 -> consultarDisponibles();
                    case 4 -> cancelarReserva();
                    case 5 -> reintentarListaEspera();
                    case 6 -> vista.mostrarReservas(modelo.getReservas());
                    case 7 -> verEstadisticas();
                    case 0 -> run = false;
                    default -> vista.mostrarMensaje("Opción inválida");
                }
            } catch (Exception ex){
                vista.mostrarMensaje("Error: " + ex.getMessage());
            }
        }
    }

    private void crearSolicitud(){
        var s = vista.leerSolicitud();
        modelo.registrarSolicitud(s);
        vista.mostrarMensaje("Solicitud registrada: " + s.getId());
    }

    private void procesarAsignacion(){
        int id = vista.leerEntero("ID de solicitud a asignar: ");
        boolean ok = modelo.asignarSalon(id);
        vista.mostrarMensaje(ok ? "Asignada ✅" : "Sin salón disponible → a lista de espera.");
    }

    private void consultarDisponibles(){
        var hoy = LocalDate.now();
        var disp = modelo.buscarSalonesDisponibles(hoy, LocalTime.of(8,0), LocalTime.of(18,0));
        vista.mostrarSalones(disp);
    }

    private void cancelarReserva(){
        int id = vista.leerEntero("ID de reserva a cancelar: ");
        boolean ok = modelo.cancelarReserva(id);
        vista.mostrarMensaje(ok ? "Reserva cancelada." : "No se encontró o ya estaba cancelada.");
    }

    private void reintentarListaEspera(){
        modelo.reintentarListaEspera();
        vista.mostrarMensaje("Reintento de asignación desde lista de espera completado.");
    }

    private void verEstadisticas(){
        int anio = LocalDate.now().getYear();
        int mes = LocalDate.now().getMonthValue();
        int cnt = modelo.conteoEventosPorMes(anio, mes);
        double ing = modelo.ingresosPorMes(anio, mes);
        vista.mostrarEstadisticas(mes, anio, cnt, ing);
    }
}
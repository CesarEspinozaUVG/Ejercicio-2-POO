import java.util.*;
import java.time.*;

public class VistaConsola implements Vista {
    private final Scanner sc = new Scanner(System.in);

    public int mostrarMenu(){
        System.out.println("\n===== Centro de Eventos =====");
        System.out.println("1) Nueva solicitud");
        System.out.println("2) Asignar salón a solicitud");
        System.out.println("3) Consultar salones disponibles (hoy 08:00-18:00)");
        System.out.println("4) Cancelar reserva");
        System.out.println("5) Ver lista de espera y reintentar asignación");
        System.out.println("6) Listar reservas");
        System.out.println("7) Estadísticas del mes actual");
        System.out.println("0) Salir");
        System.out.print("Opción: ");
        String line = sc.nextLine().trim();
        return line.isEmpty() ? -1 : Integer.parseInt(line);
    }

    public int leerEntero(String prompt){
        System.out.print(prompt);
        return Integer.parseInt(sc.nextLine().trim());
    }

    public Solicitud leerSolicitud(){
        System.out.print("ID solicitud: "); int id = Integer.parseInt(sc.nextLine());
        System.out.print("Encargado: "); String enc = sc.nextLine();
        System.out.print("Nombre del evento: "); String nom = sc.nextLine();
        System.out.print("Tipo de evento: "); String tipoE = sc.nextLine();
        System.out.print("Fecha (YYYY-MM-DD): "); LocalDate f = LocalDate.parse(sc.nextLine());
        System.out.print("Hora inicio (HH:MM): "); LocalTime hi = LocalTime.parse(sc.nextLine());
        System.out.print("Hora fin (HH:MM): "); LocalTime hf = LocalTime.parse(sc.nextLine());
        System.out.print("Asistentes: "); int asis = Integer.parseInt(sc.nextLine());
        System.out.print("¿VIP? (true/false): "); boolean vip = Boolean.parseBoolean(sc.nextLine());
        System.out.print("¿Depósito pagado? (true/false): "); boolean dep = Boolean.parseBoolean(sc.nextLine());
        return new Solicitud(id, enc, nom, tipoE, f, hi, hf, asis, vip, dep);
    }

    public void mostrarMensaje(String msg){ System.out.println(msg); }

    public void mostrarReservas(Reserva[] r){
        if (r == null || r.length == 0) {
            System.out.println("No hay reservas registradas.");
            return;
        }
        System.out.println("=== Reservas ===");
        for (Reserva x : r) System.out.println(x);
    }

    public void mostrarSalones(Salon[] s){
        if (s == null || s.length == 0) {
            System.out.println("No hay salones disponibles en ese horario.");
            return;
        }
        System.out.println("=== Salones disponibles ===");
        for(Salon x: s) System.out.println(" - " + x);
    }

    public void mostrarEstadisticas(int mes, int anio, int cnt, double ingresos){
        System.out.printf("Mes %d/%d: eventos=%d, ingresos=Q%.2f%n", mes, anio, cnt, ingresos);
    }
}
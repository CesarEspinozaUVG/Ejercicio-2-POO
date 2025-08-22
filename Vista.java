public interface Vista {
    int mostrarMenu();
    Solicitud leerSolicitud();
    int leerEntero(String prompt);
    void mostrarMensaje(String msg);
    void mostrarReservas(Reserva[] r);
    void mostrarSalones(Salon[] s);
    void mostrarEstadisticas(int mes, int anio, int cnt, double ingresos);
}
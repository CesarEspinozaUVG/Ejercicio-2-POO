public class Principal {
    public static void main(String[] args) {
        Eventos modelo = new Eventos(50, 200, 200, 100); // tamaños máximos
        modelo.cargarSalonesIniciales();
        Vista vista = new VistaConsola();
        Controlador ctrl = new Controlador(modelo, vista);
        ctrl.iniciar();
    }
}
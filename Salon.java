public class Salon {
    private int numero;
    private TipoSalon tipo;
    private int capacidad;
    private double costoHora;

    public Salon(int numero, TipoSalon tipo, int capacidad, double costoHora) {
        this.numero = numero;
        this.tipo = tipo;
        this.capacidad = capacidad;
        this.costoHora = costoHora;
    }

    public int getNumero() { return numero; }
    public TipoSalon getTipo() { return tipo; }
    public int getCapacidad() { return capacidad; }
    public double getCostoHora() { return costoHora; }

    public boolean esGrande() { return tipo == TipoSalon.GRANDE; }

    @Override
    public String toString() {
        return "#" + numero + " (" + tipo + ") cap=" + capacidad + " Q/h=" + costoHora;
    }
}
public class ServicioTecnico implements Vendible {

    private String descripcion;
    private double tarifaHora;
    private int horas;

    public ServicioTecnico(String descripcion, double tarifaHora, int horas) {
        this.descripcion = descripcion;
        this.tarifaHora = tarifaHora;
        this.horas = horas;
    }

    @Override
    public double calcularPrecioFinal() {
        return (tarifaHora * horas) * 1.19;
    }

    @Override
    public void mostrarFactura() {
        System.out.println(" FACTURA SERVICIO ");
        System.out.println("Servicio: " + descripcion);
        System.out.println("Horas: " + horas + " x $" + tarifaHora);
        System.out.println("Total a pagar: $" + calcularPrecioFinal());
    }
}
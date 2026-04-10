public class Libro extends Producto implements Vendible {

    private double impuesto = 0.19;

    public Libro(String nombre, double precioBase) {
        super(nombre, precioBase);
    }

    @Override
    public double calcularDescuento() {
        return precioBase * 0.10;
    }

    @Override
    public double calcularPrecioFinal() {
        double conDescuento = precioBase - calcularDescuento();
        return conDescuento + (conDescuento * impuesto);
    }

    @Override
    public void mostrarFactura() {
        System.out.println(" FACTURA LIBRO ");
        mostrarInfo();
        System.out.println("Descuento: $" + calcularDescuento());
        System.out.println("Total a pagar: $" + calcularPrecioFinal());
    }
}

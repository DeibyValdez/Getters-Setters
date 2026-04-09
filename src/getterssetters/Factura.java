package getterssetters;

public class Factura {

    private String codigoFactura;
    private String descripcion;
    private int cantidad;
    private double precioUnitario;

    public Factura(String codigoFactura, String descripcion, int cantidad, double precioUnitario) {
        super();
        this.codigoFactura = codigoFactura;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    public String getCodigoFactura() {
        return codigoFactura;
    }

    public void setCodigoFactura(String codigoFactura) {
        this.codigoFactura = codigoFactura;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("Error: la cantidad debe ser mayor a 0.");
        } else {
            this.cantidad = cantidad;
        }
    }

    public double getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(double precioUnitario) {
        if (precioUnitario <= 0) {
            System.out.println("Error: el precio unitario debe ser mayor a 0.");
        } else {
            this.precioUnitario = precioUnitario;
        }
    }

    public double calcularTotal() {
        return cantidad * precioUnitario;
    }

    public void mostrarFactura() {
        System.out.println("=== FACTURA ===");
        System.out.println("Codigo:          " + codigoFactura);
        System.out.println("Descripcion:     " + descripcion);
        System.out.println("Cantidad:        " + cantidad);
        System.out.printf( "Precio unitario: Q%.2f%n", precioUnitario);
        System.out.printf( "Total:           Q%.2f%n", calcularTotal());
        System.out.println("===============");
    }
}
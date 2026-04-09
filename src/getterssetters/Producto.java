package getterssetters;

public class Producto {

    private int codigo;
    private String nombre;
    private double precio;
    private int stock;

    public Producto(int codigo, String nombre, double precio, int stock) {
        super();
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    // El precio siempre debe ser positivo
    public void setPrecio(double precio) {
        if (precio <= 0) {
            System.out.println("Error: el precio debe ser mayor a 0.");
        } else {
            this.precio = precio;
        }
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        if (stock < 0) {
            System.out.println("Error: el stock no puede ser negativo.");
        } else {
            this.stock = stock;
        }
    }

    // Descuenta del stock si hay suficientes unidades
    public void vender(int cantidad) {
        if (cantidad <= 0) {
            System.out.println("La cantidad a vender debe ser mayor a 0.");
        } else if (cantidad > stock) {
            System.out.println("Stock insuficiente. Disponible: " + stock);
        } else {
            stock -= cantidad;
            System.out.println("Venta exitosa. Stock restante: " + stock);
        }
    }

    public void mostrarProducto() {
        System.out.println("Codigo: " + codigo + " | Nombre: " + nombre
                + " | Precio: Q" + precio + " | Stock: " + stock);
    }
}
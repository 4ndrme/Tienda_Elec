package ec.edu.puce;

public class Producto {
    private String nombre;
    private int stock;
    private double precio;

    public Producto(String nombre, int stock, double precio) {
        this.nombre = nombre;
        this.stock = stock;
        this.precio = precio;
    }

    public String getNombre() {
        return nombre;
    }

    public int getStock() {
        return stock;
    }

    public double getPrecio() {
        return precio;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    // CORRECCIÓN: El parámetro ahora es double, no float
    public void setPrecio(double precio) {
        this.precio = precio;
    }

    // METODOS

    public void agregarProducto(Categoria categoria) {
        categoria.getProductos().add(this);
    }

    public void quitarProducto(Categoria categoria) {
        categoria.getProductos().remove(this);
    }

    // TEXTO
    @Override
    public String toString() {
        return nombre + " - " + stock + " - " + precio;
    }
}
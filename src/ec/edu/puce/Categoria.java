package ec.edu.puce;

import java.util.ArrayList;
import java.util.List;

public class Categoria {
    private String nombre;
    private List<Categoria> subCategorias;
    private List<Producto> productos;

    public Categoria(String nombre) {
        this.nombre = nombre;
        this.subCategorias = new ArrayList<>();
        this.productos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public List<Categoria> getSubCategorias() {
        return subCategorias;
    }

    public void setSubCategorias(List<Categoria> subCategorias) {
        this.subCategorias = subCategorias;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }

    // METODOS

    public void agregarProducto(Producto p) {
        this.productos.add(p);
    }

    public void quitarProducto(Producto p) {
        this.productos.remove(p);
    }

    public void agregarSubCategoria(Categoria c) {
        this.subCategorias.add(c);
    }

    public void quitarSubCategoria(Categoria c) {
        this.subCategorias.remove(c);
    }
}
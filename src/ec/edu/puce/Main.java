package ec.edu.puce;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    static List<Categoria> inventario = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        // Categorias y prodcutos base
        Categoria catTelefonos = new Categoria("telefonos");
        Categoria catElectrodomesticos = new Categoria("electrodomesticos");

        Producto celular = new Producto("Samsung S10", 40, 12.5);
        Producto microondas = new Producto("Microondas Astro", 100, 14.5);

        celular.agregarProducto(catTelefonos);
        microondas.agregarProducto(catElectrodomesticos);

        inventario.add(catTelefonos);
        inventario.add(catElectrodomesticos);

        while (true) {
            System.out.println("\n||||||||| SISTEMA DE TIENDA |||||||||");
            System.out.println("1. Agregar Categoria");
            System.out.println("2. Quitar Categoria");
            System.out.println("3. Agregar Producto");
            System.out.println("4. Quitar Producto");
            System.out.println("5. Ver Inventario Completo");
            System.out.println("6. Buscar Producto");
            System.out.println("7. Buscar Categoria y ver productos");
            System.out.println("8. Salir");
            System.out.print("Ingrese el número de opcion: ");

            String input = scanner.nextLine();
            int opcion;
            try {
                opcion = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese una opcion valida.");
                continue;
            }

            if (opcion == 1) {
                System.out.print("Ingrese el nombre de la categoria: ");
                String nombre = scanner.nextLine();
                inventario.add(new Categoria(nombre));
                System.out.println("Categoria registrada con exito.");
            }
            else if (opcion == 2) {
                System.out.print("Ingrese el nombre de la categoria a eliminar: ");
                String nombre = scanner.nextLine();
                Categoria cat = buscarCategoria(nombre);

                if (cat != null) {
                    inventario.remove(cat);
                    System.out.println("Categoria eliminada.");
                } else {
                    System.out.println("Categoría no encontrada.");
                }
            }
            else if (opcion == 3) {
                System.out.print("Ingrese el nombre de la categoría a la que pertenece el producto: ");
                String nombreCat = scanner.nextLine();
                Categoria cat = buscarCategoria(nombreCat);

                if (cat == null) {
                    System.out.println("Error: La categoría no existe. DEBE SER CREADA PRIMERO.");
                    continue;
                }

                System.out.print("Ingrese el nombre del producto: ");
                String nombreProd = scanner.nextLine();
                try {
                    System.out.print("Ingrese el stock: ");
                    int stock = Integer.parseInt(scanner.nextLine());
                    System.out.print("Ingrese el precio: ");
                    double precio = Double.parseDouble(scanner.nextLine());

                    Producto nuevoProducto = new Producto(nombreProd, stock, precio);
                    nuevoProducto.agregarProducto(cat);

                    System.out.println("Producto agregado con Exito.");
                } catch (NumberFormatException e) {
                    System.out.println("Error: El stock y precio deben ser numeros.");
                }
            }
            else if (opcion == 4) {
                System.out.print("Ingrese la categoría del producto: ");
                String nombreCat = scanner.nextLine();
                Categoria cat = buscarCategoria(nombreCat);

                if (cat == null) {
                    System.out.println("Categoría no encontrada.");
                    continue;
                }

                System.out.print("Ingrese el nombre del producto a quitar: ");
                String nombreProd = scanner.nextLine();
                Producto prod = buscarProductoEnCategoria(cat, nombreProd);

                if (prod != null) {
                    prod.quitarProducto(cat);
                    System.out.println("Producto eliminado.");
                } else {
                    System.out.println("El producto no existe en esta categoría.");
                }
            }
            else if (opcion == 5) {
                verInventario();
            }
            else if (opcion == 6) {
                System.out.print("Ingrese el nombre del producto a buscar: ");
                String nombreProd = scanner.nextLine();
                buscarProductoGeneral(nombreProd);
            }
            else if (opcion == 7) {
                System.out.print("Ingrese la categoría que desea revisar: ");
                String nombreCat = scanner.nextLine();
                Categoria cat = buscarCategoria(nombreCat);

                if (cat != null) {
                    System.out.println("\n--- Productos de la categoría: " + cat.getNombre() + " ---");
                    if (cat.getProductos().isEmpty()) {
                        System.out.println("No hay productos registrados aquí.");
                    } else {
                        for (Producto p : cat.getProductos()) {
                            System.out.println("> " + p.getNombre());
                        }
                    }
                } else {
                    System.out.println("Categoría no encontrada.");
                }
            }
            else if (opcion == 8) {
                System.out.println("Cerrando el sistema...");
                break;
            }
            else {
                System.out.println("Ingrese una opción dentro del rango.");
            }
        }
    }

    // METODOS

    static void verInventario() {
        if (inventario.isEmpty()) {
            System.out.println("El inventario está completamente vacío.");
            return;
        }

        System.out.println("\n--- INVENTARIO COMPLETO ---");
        for (Categoria cat : inventario) {
            for (Producto prod : cat.getProductos()) {
                System.out.println(prod.getNombre() + "|" + cat.getNombre() + "|" +
                        ", con un stock de " + prod.getStock() +
                        ", un valor de $" + prod.getPrecio() + " por unidad");
            }
        }
    }

    static void buscarProductoGeneral(String nombreProd) {
        boolean encontrado = false;
        for (Categoria cat : inventario) {
            for (Producto prod : cat.getProductos()) {
                if (prod.getNombre().equalsIgnoreCase(nombreProd)) {
                    System.out.println("Encontrado: " + prod.getNombre() +
                            " | Categoría: " + cat.getNombre() +
                            " | Stock: " + prod.getStock() +
                            " | Precio: $" + prod.getPrecio());
                    encontrado = true;
                }
            }
        }
        if (!encontrado) {
            System.out.println("El producto no fue encontrado en ninguna categoría.");
        }
    }

    static Categoria buscarCategoria(String nombre) {
        for (Categoria cat : inventario) {
            if (cat.getNombre().equalsIgnoreCase(nombre)) {
                return cat;
            }
        }
        return null;
    }

    static Producto buscarProductoEnCategoria(Categoria cat, String nombreProd) {
        for (Producto prod : cat.getProductos()) {
            if (prod.getNombre().equalsIgnoreCase(nombreProd)) {
                return prod;
            }
        }
        return null;
    }
}
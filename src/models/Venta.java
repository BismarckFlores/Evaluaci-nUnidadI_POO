package models;

import java.util.ArrayList;
import java.util.List;

public class Venta {
    private Producto[] productos = new Producto[0];
    private final List<Producto> comprados = new ArrayList<>();
    private double totalPagar = 0;

    public Venta() {
    }

    public Venta(Producto[] productos) {
        this.productos = productos;
    }

    public void mostrarProductos() {
        for (var p : productos) System.out.println(p);
    }

    public void mostrarCarrito() {
        System.out.println("\n--- CARRITO DE COMPRAS ---");
        for (var p : comprados) System.out.println(p);
        System.out.println("\n--------------------------");
    }

    public void procesarVenta(String id, int cantidad) {
        for (Producto p : productos) {
            if (p.getId().equals(id)) {
                if (p.getCantidad() >= cantidad) {
                    p.setCantidad(p.getCantidad() - cantidad);
                    totalPagar += p.getPrecio() * cantidad;

                    Producto productoEnCarrito = null;
                    for (Producto comprado : comprados) {
                        if (comprado.getId().equals(id)) {
                            productoEnCarrito = comprado;
                            break;
                        }
                    }

                    if (productoEnCarrito != null) {
                        productoEnCarrito.setCantidad(productoEnCarrito.getCantidad() + cantidad);
                    } else {
                        comprados.add(new Producto(p.getId(), p.getNombre(), p.getPrecio(), cantidad));
                    }

                    System.out.println("Venta exitosa: " + cantidad + "x " + p.getNombre());
                } else {
                    System.err.println("Error: Stock insuficiente para " + p.getNombre());
                }
                return;
            }
        }
        System.err.println("Error: Producto con ID " + id + " no encontrado.");
    }

    public void mostrarTotal() {
        mostrarCarrito();
        System.out.println("Total a pagar: $" + totalPagar);
    }
}

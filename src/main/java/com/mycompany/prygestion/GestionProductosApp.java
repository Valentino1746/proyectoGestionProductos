/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.prygestion;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors; 

public class GestionProductosApp {
    
    private List<Producto> inventario;

    public GestionProductosApp() {
        this.inventario = new ArrayList<>();
        inicializarInventario(); 
    }
    
    public void inicializarInventario() {
        // Datos de ejemplo para el inventario
        System.out.println("-> Inicializando inventario...");
        inventario.add(new Producto("Laptop Cuantica", "Electrónica", 1200.00, 5, true));
        inventario.add(new Producto("PeraPhone X", "Electrónica", 850.50, 12, true));
        inventario.add(new Producto("Mesa de Centro", "Hogar", 150.99, 8, true));
        inventario.add(new Producto("Silla Ergonómica", "Hogar", 75.00, 20, true));
        inventario.add(new Producto("Monitor 4K", "Electrónica", 350.00, 0, false)); // No disponible
        inventario.add(new Producto("Cafetera Deluxe", "Hogar", 45.90, 15, true));
        System.out.println("-> Inventario inicializado con " + inventario.size() + " productos.");
    }
    
    // Método de orden superior
    public void ejecutarOperacion(String titulo, Runnable operacion) {
        System.out.println("\n=======================================================");
        System.out.println("=== " + titulo.toUpperCase() + " ===");
        System.out.println("=======================================================");
        
        operacion.run();
        
        System.out.println("-------------------------------------------------------");
        System.out.println("Operación completada.");
    }

    public static void main(String[] args) {
        GestionProductosApp app = new GestionProductosApp();
        
        Runnable mostrarCatalogo = () -> {
            System.out.println(String.format("| %-20s | %-15s | %10s | %5s | %-10s |", 
                                            "Nombre", "Categoría", "Precio", "Stock", "Disponible"));
            System.out.println("-------------------------------------------------------");

            app.inventario.stream() 
                    .forEach(System.out::println);
        };
        
        Runnable calcularEstadisticas = () -> {
            List<Producto> disponibles = app.inventario.stream()
                .filter(Producto::isDisponible)
                .collect(Collectors.toList());

            // a) El precio promedio de los productos disponibles 
            double precioPromedio = disponibles.stream()
                .mapToDouble(Producto::getPrecio)
                .average()
                .orElse(0.0);
            
            // b) El número total de productos en stock 
            int totalStock = app.inventario.stream()
                .mapToInt(Producto::getStock)
                .sum();
            
            // c) El producto más caro 
            Producto masCaro = app.inventario.stream()
                .max((p1, p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()))
                .orElse(null);

            // d) El producto más barato 
            Producto masBarato = app.inventario.stream()
                .min((p1, p2) -> Double.compare(p1.getPrecio(), p2.getPrecio()))
                .orElse(null);

            System.out.printf("Precio promedio (Disponibles): $%.2f%n", precioPromedio);
            System.out.println("Stock Total de Productos: " + totalStock);
            System.out.println("Producto más caro: " + (masCaro != null ? masCaro.getNombre() + " ($" + masCaro.getPrecio() + ")" : "N/A"));
            System.out.println("Producto más barato: " + (masBarato != null ? masBarato.getNombre() + " ($" + masBarato.getPrecio() + ")" : "N/A"));
        };
        
        final String CATEGORIA_DESCUENTO = "Electrónica";
        final double PORCENTAJE_DESCUENTO = 0.10; 

        Runnable aplicarDescuento = () -> {
            System.out.printf("Aplicando %.0f%% de descuento a la categoría '%s'...%n", 
                              PORCENTAJE_DESCUENTO * 100, CATEGORIA_DESCUENTO);
            
            app.inventario.stream()
                .filter(p -> p.getCategoria().equals(CATEGORIA_DESCUENTO)) 
                .forEach(p -> {
                    double nuevoPrecio = p.getPrecio() * (1 - PORCENTAJE_DESCUENTO);
                    p.setPrecio(nuevoPrecio); 
                });
            
            System.out.println("\nCatálogo después del descuento:");
            mostrarCatalogo.run(); 
        };

        // Ejecución de las Operaciones    
        app.ejecutarOperacion("Mostrar Catálogo Inicial", mostrarCatalogo);
        app.ejecutarOperacion("Calcular Estadísticas", calcularEstadisticas);
        app.ejecutarOperacion("Aplicar Descuento", aplicarDescuento);
        

    }
}


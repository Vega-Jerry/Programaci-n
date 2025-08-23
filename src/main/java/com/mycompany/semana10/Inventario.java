/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.semana10;

/**
 *
 * @author Jerry Vega
 */

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Producto {
    private String nombre;
    private int cantidad;

    public Producto(String nombre, int cantidad) {
        this.nombre = nombre;
        this.cantidad = cantidad;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }
}

public class Inventario {
    private Map<String, Producto> productos;
    private String archivo;

    public Inventario(String archivo) {
        this.archivo = archivo;
        this.productos = new HashMap<>();
        cargarProductos();
    }

    private void cargarProductos() {
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split(",");
                if (partes.length == 2) {
                    String nombre = partes[0];
                    int cantidad = Integer.parseInt(partes[1]);
                    productos.put(nombre, new Producto(nombre, cantidad));
                }
            }
        } catch (IOException e) {
            System.out.println("El archivo " + archivo + " no existe. Se creará uno nuevo.");
        } catch (Exception e) {
            System.out.println("Error al cargar productos: " + e.getMessage());
        }
    }

    private void guardarProductos() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(archivo))) {
            for (Producto producto : productos.values()) {
                writer.write(producto.getNombre() + "," + producto.getCantidad());
                writer.newLine();
            }
            System.out.println("Productos guardados exitosamente.");
        } catch (IOException e) {
            System.out.println("Error al guardar productos: " + e.getMessage());
        }
    }

    public void añadirProducto(String nombre, int cantidad) {
        if (productos.containsKey(nombre)) {
            System.out.println("El producto ya existe en el inventario.");
        } else {
            productos.put(nombre, new Producto(nombre, cantidad));
            guardarProductos();
            System.out.println("Producto " + nombre + " añadido exitosamente.");
        }
    }

    public void actualizarProducto(String nombre, int cantidad) {
        if (productos.containsKey(nombre)) {
            productos.get(nombre).setCantidad(cantidad);
            guardarProductos();
            System.out.println("Producto " + nombre + " actualizado exitosamente.");
        } else {
            System.out.println("El producto no existe en el inventario.");
        }
    }

    public void eliminarProducto(String nombre) {
        if (productos.containsKey(nombre)) {
            productos.remove(nombre);
            guardarProductos();
            System.out.println("Producto " + nombre + " eliminado exitosamente.");
        } else {
            System.out.println("El producto no existe en el inventario.");
        }
    }

    public void mostrarProductos() {
        for (Producto producto : productos.values()) {
            System.out.println("Nombre: " + producto.getNombre() + ", Cantidad: " + producto.getCantidad());
        }
    }

    public static void main(String[] args) {
        Inventario inventario = new Inventario("inventario.txt");
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Añadir producto");
            System.out.println("2. Actualizar producto");
            System.out.println("3. Eliminar producto");
            System.out.println("4. Mostrar productos");
            System.out.println("5. Salir");

            System.out.print("Ingrese su opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine(); // Consumir el salto de línea

            switch (opcion) {
                case 1:
                    System.out.print("Ingrese el nombre del producto: ");
                    String nombre = scanner.nextLine();
                    System.out.print("Ingrese la cantidad del producto: ");
                    int cantidad = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea
                    inventario.añadirProducto(nombre, cantidad);
                    break;
                case 2:
                    System.out.print("Ingrese el nombre del producto: ");
                    nombre = scanner.nextLine();
                    System.out.print("Ingrese la cantidad del producto: ");
                    cantidad = scanner.nextInt();
                    scanner.nextLine(); // Consumir el salto de línea
            }
        }}}
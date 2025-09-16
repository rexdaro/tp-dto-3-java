package com.ejemplo.app;

import com.ejemplo.model.Producto;
import com.ejemplo.dto.ProductoRecord;

import java.util.ArrayList;
import java.util.List;

public class MainRecord {
    public static void main(String[] args) {
        // Crear objetos Producto (clásicos)
        Producto p1 = new Producto("P001", "Teclado", "Logitech", 3500.0);
        Producto p2 = new Producto("P002", "Mouse", "Genius", 2000.0);

        // Crear objetos ProductoRecord a partir de los Producto
        ProductoRecord pr1 = new ProductoRecord(p1.getCodigo(), p1.getNombre(), p1.getPrecio());
        ProductoRecord pr2 = new ProductoRecord(p2.getCodigo(), p2.getNombre(), p2.getPrecio());

        // Guardarlos en una lista
        List<ProductoRecord> lista = new ArrayList<>();
        lista.add(pr1);
        lista.add(pr2);

        // Mostrar los productos en consola
        System.out.println("Lista de ProductoRecord:");
        for (ProductoRecord pr : lista) {
            System.out.println(pr);
        }
    }
}

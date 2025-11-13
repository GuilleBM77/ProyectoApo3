/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.LinkedList;

public class GestionarProductos {
    private static LinkedList<Producto> listaProductos = new LinkedList<>();

    static {
        // Lista fija de comidas disponibles
        listaProductos.add(new Producto("1", "Hamburguesa", 15000));
        listaProductos.add(new Producto("2", "Perro caliente", 12000));
        listaProductos.add(new Producto("3", "Pizza", 20000));
        listaProductos.add(new Producto("4", "Salchipapa", 10000));
        listaProductos.add(new Producto("5", "Empanada", 3000));
    }

    public static LinkedList<Producto> getListaProductos() {
        return listaProductos;
    }
}
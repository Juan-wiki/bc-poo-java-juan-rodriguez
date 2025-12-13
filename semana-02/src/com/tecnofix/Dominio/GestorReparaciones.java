package com.tecnofix;

import java.util.ArrayList;


public class GestorReparaciones {
    private String nombreTaller;
    private ArrayList<RepairOrder> ordenes;


    public GestorReparaciones(String nombreTaller) {
        this.nombreTaller = nombreTaller;
        this.ordenes = new ArrayList<>();
    }


    public void agregarOrden(RepairOrder orden) {
        if (orden != null) ordenes.add(orden);
    }


    public void mostrarTodas() {
        System.out.println("--- Taller: " + nombreTaller + " ---\n");
        if (ordenes.isEmpty()) {
            System.out.println("No hay órdenes registradas.");
            return;
        }
        for (RepairOrder orden : ordenes) {
            orden.mostrarDetalles();
        }
    }


    public int contarOrdenes() {
        return ordenes.size();
    }
}


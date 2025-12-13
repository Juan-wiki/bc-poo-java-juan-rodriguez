package com.tecnofix.Dominio;

import java.util.ArrayList;

public class GestorReparaciones {

    private final String nombreTaller;
    private final ArrayList<RepairOrder> listaOrdenes;

    public GestorReparaciones(String nombreTaller) {
        if (nombreTaller == null || nombreTaller.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del taller es obligatorio.");
        }
        this.nombreTaller = nombreTaller;
        this.listaOrdenes = new ArrayList<>();
    }

    public void agregarOrden(RepairOrder orden) {
        if (orden == null) {
            throw new IllegalArgumentException("No se puede agregar una orden nula.");
        }
        listaOrdenes.add(orden);
        System.out.println("⭐ Orden " + orden.getCodigo() + " registrada en " + nombreTaller);
    }

    public void mostrarTodas() {
        System.out.println("\n--- Reporte de Órdenes en " + nombreTaller + " ---");
        if (listaOrdenes.isEmpty()) {
            System.out.println("No hay órdenes registradas.");
            return;
        }
        for (RepairOrder orden : listaOrdenes) {

            System.out.println(orden.getDetalleCompleto());
        }
        System.out.println("Total de órdenes: " + listaOrdenes.size());
    }

    public int contarOrdenes() {
        return listaOrdenes.size();
    }

    public String getNombreTaller() {
        return nombreTaller;
    }
}
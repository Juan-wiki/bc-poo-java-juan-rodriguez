package com.tecnofix;

import java.util.ArrayList;

public class GestorReparaciones {

    // Aplicamos 'final' ya que el nombre del taller y la lista de órdenes
    // se inicializan una sola vez y no deberían cambiar (inmutabilidad).
    private final String nombreTaller;
    private final ArrayList<RepairOrder> listaOrdenes; // USO DE ARRAYLIST

    // Constructor único (no necesita sobrecarga)
    public GestorReparaciones(String nombreTaller) {
        if (nombreTaller == null || nombreTaller.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del taller es obligatorio.");
        }
        this.nombreTaller = nombreTaller;
        this.listaOrdenes = new ArrayList<>();
    }

    // Método de negocio: Agregar Orden
    public void agregarOrden(RepairOrder orden) {
        if (orden == null) {
            throw new IllegalArgumentException("No se puede agregar una orden nula.");
        }
        listaOrdenes.add(orden);
        System.out.println("⭐ Orden " + orden.getCodigo() + " registrada en " + nombreTaller);
    }

    // Método de negocio: Mostrar todas las órdenes (usando el nombre 'mostrarTodas' de tu código)
    public void mostrarTodas() {
        System.out.println("\n--- Reporte de Órdenes en " + nombreTaller + " ---");
        if (listaOrdenes.isEmpty()) {
            System.out.println("No hay órdenes registradas.");
            return;
        }
        for (RepairOrder orden : listaOrdenes) {
            // Llama al método de resumen de la Orden (de la Semana 02)
            // Asegúrate de que este método exista en RepairOrder.java
            System.out.println(orden.getDetalleCompleto());
        }
        System.out.println("Total de órdenes: " + listaOrdenes.size());
    }

    // Método de negocio: Contar órdenes (usado para demostrar métodos)
    public int contarOrdenes() {
        return listaOrdenes.size();
    }

    // GETTER para el nombre del taller
    public String getNombreTaller() {
        return nombreTaller;
    }
}
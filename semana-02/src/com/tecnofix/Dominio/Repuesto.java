package com.tecnofix;

public class Repuesto {
    private String nombre;
    private String numeroParte;
    private double costoUnitario;
    private int stockDisponible;

    public Repuesto(String nombre, String numeroParte, double costoUnitario, int stockDisponible) {
        this.nombre = nombre;
        this.numeroParte = numeroParte;
        this.costoUnitario = costoUnitario;
        this.stockDisponible = stockDisponible;
    }

    // Método de Negocio: Verifica si hay stock antes de usarlo.
    public boolean usarRepuesto() {
        if (stockDisponible > 0) {
            stockDisponible--;
            return true;
        }
        return false;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public double getCostoUnitario() { return costoUnitario; }
    // ... (otros Getters y Setters)
}
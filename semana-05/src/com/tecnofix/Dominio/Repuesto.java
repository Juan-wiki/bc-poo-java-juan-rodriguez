package com.tecnofix.Dominio;

public class Repuesto {
    private final String nombre;
    private double costoUnitario;
    private int stockDisponible;

    public Repuesto(String nombre, String numeroParte, double costoUnitario, int stockDisponible) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del repuesto es obligatorio.");
        }
        if (numeroParte == null || numeroParte.trim().isEmpty()) {
            throw new IllegalArgumentException("El número de parte es obligatorio.");
        }

        this.nombre = nombre;
        setCostoUnitario(costoUnitario); // Llama al setter para validar
        setStockDisponible(stockDisponible); // Llama al setter para validar
    }

    public Repuesto(String nombre, String numeroParte, double costoUnitario) {

        this(nombre, numeroParte, costoUnitario, 0);
    }

    public boolean usarRepuesto() {
        if (stockDisponible > 0) {
            stockDisponible--;
            return true;
        }
        return false;
    }

    public String getNombre() { return nombre; }
    public double getCostoUnitario() { return costoUnitario; }
    public int getStockDisponible() { return stockDisponible; }


    public void setCostoUnitario(double costoUnitario) {
        if (costoUnitario <= 0) {
            throw new IllegalArgumentException("El costo unitario debe ser mayor a cero.");
        }
        this.costoUnitario = costoUnitario;
    }

    public void setStockDisponible(int stockDisponible) {
        if (stockDisponible < 0) {
            throw new IllegalArgumentException("El stock no puede ser negativo.");
        }
        this.stockDisponible = stockDisponible;
    }
}
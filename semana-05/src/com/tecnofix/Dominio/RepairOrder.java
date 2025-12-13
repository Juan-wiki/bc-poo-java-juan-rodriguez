package com.tecnofix.Dominio;

public class RepairOrder {
    private final String codigo;
    private double costoEstimado;

    public RepairOrder(String codigo, String tipoServicio, double costoEstimado, Cliente cliente, Tecnico tecnico, Dispositivo dispositivo) {
        validarCosto(costoEstimado);


        this.codigo = codigo;
        this.costoEstimado = costoEstimado;
    }

    public RepairOrder(String codigo, Cliente cliente, Dispositivo dispositivo) {

        this(codigo, "Diagnóstico inicial", 0.0, cliente,
                new Tecnico("Técnico sin asignar", "0000", "General", 0),
                dispositivo);
    }

    private void validarCosto(double costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo estimado no puede ser negativo.");
        }
    }

    public void setCostoEstimado(double costoEstimado) {
        validarCosto(costoEstimado);
        this.costoEstimado = costoEstimado;
    }

    public String getCodigo() { return codigo; }
    public double getCostoEstimado() { return costoEstimado; }

    public boolean getDetalleCompleto() {
        return  true;
    }
}
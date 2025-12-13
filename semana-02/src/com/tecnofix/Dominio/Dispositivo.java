package com.tecnofix;

public class Dispositivo {
    // ATRIBUTOS PRIVADOS
    private String tipo;
    private String marca;
    private String modelo;
    private String descripcionFalla;
    private String estado;

    // CONSTRUCTOR (Igual)
    public Dispositivo(String tipo, String marca, String modelo, String descripcionFalla, String estado) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.descripcionFalla = descripcionFalla;
        this.estado = estado;
    }

    // MÉTODO DE NEGOCIO: Simula el diagnóstico
    public String diagnosticar() {
        return "Diagnóstico iniciado para " + marca + " " + modelo + ". Falla: " + descripcionFalla;
    }

    // GETTERS
    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public String getDescripcionFalla() { return descripcionFalla; }
    public String getEstado() { return estado; }

    // SETTERS
    public void setDescripcionFalla(String descripcionFalla) { this.descripcionFalla = descripcionFalla; }
    public void setEstado(String estado) { this.estado = estado; }
}
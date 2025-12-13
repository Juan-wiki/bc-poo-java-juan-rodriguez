package com.tecnofix.Dominio;

public class Dispositivo {
    private final String tipo;
    private final String marca;

    public Dispositivo(String tipo, String marca, String modelo, String descripcionFalla, String estado) {
        validarExistencia(tipo, "Tipo");
        validarExistencia(marca, "Marca");
        validarExistencia(modelo, "Modelo");

        this.tipo = tipo;
        this.marca = marca;
        setEstado(estado);
    }

    public Dispositivo(String tipo, String marca, String modelo) {

        this(tipo, marca, modelo, "Falla no reportada inicialmente", "Pendiente");
    }

    // MÉTODO PRIVADO AUXILIAR (Ejercicio 1 y 3)
    private void validarExistencia(String valor, String nombreCampo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(nombreCampo + " es obligatorio para el Dispositivo.");
        }
    }

    public void setEstado(String estado) {

        String estadoNormalizado = estado.toLowerCase().trim();
        if (estadoNormalizado.equals("pendiente") ||
                estadoNormalizado.equals("en reparación") ||
                estadoNormalizado.equals("reparado") ||
                estadoNormalizado.equals("entregado")) {
        } else {
            throw new IllegalArgumentException("Estado de dispositivo inválido: " + estado);
        }
    }

    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }

    public String getModelo() {
        return getModelo();
    }

}
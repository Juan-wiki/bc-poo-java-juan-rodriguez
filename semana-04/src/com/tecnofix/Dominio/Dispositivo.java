package com.tecnofix;

public class Dispositivo {
    private final String tipo;
    private final String marca;

    // CONSTRUCTOR 1: Completo (Llama al método privado para validación de existencia)
    public Dispositivo(String tipo, String marca, String modelo, String descripcionFalla, String estado) {
        validarExistencia(tipo, "Tipo");
        validarExistencia(marca, "Marca");
        validarExistencia(modelo, "Modelo");

        this.tipo = tipo;
        this.marca = marca;
        setEstado(estado); // Llama al setter con validación de estados válidos
    }

    // CONSTRUCTOR 2: Parcial (Sobrecarga - sin descripción de falla ni estado inicial)
    public Dispositivo(String tipo, String marca, String modelo) {
        // Llama al constructor completo
        this(tipo, marca, modelo, "Falla no reportada inicialmente", "Pendiente");
    }

    // MÉTODO PRIVADO AUXILIAR (Ejercicio 1 y 3)
    private void validarExistencia(String valor, String nombreCampo) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException(nombreCampo + " es obligatorio para el Dispositivo.");
        }
    }

    // SETTER con Validación (Ej: Solo permite ciertos estados)
    public void setEstado(String estado) {
        // Validacion: Rangos válidos
        String estadoNormalizado = estado.toLowerCase().trim();
        if (estadoNormalizado.equals("pendiente") ||
                estadoNormalizado.equals("en reparación") ||
                estadoNormalizado.equals("reparado") ||
                estadoNormalizado.equals("entregado")) {
        } else {
            throw new IllegalArgumentException("Estado de dispositivo inválido: " + estado);
        }
    }

    // GETTERS (debes incluir todos)
    public String getTipo() { return tipo; }
    public String getMarca() { return marca; }

    public String getModelo() {
        return getModelo();
    }
    //...
}
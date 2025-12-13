package com.tecnofix;

public class Tecnico {
    private String nombreCompleto;
    private String cedula;
    private String especialidad;
    private int experienciaAnios;

    public Tecnico(String nombreCompleto, String cedula, String especialidad, int experienciaAnios) {
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.especialidad = especialidad;
        this.experienciaAnios = experienciaAnios;
    }

    // Método de Negocio
    public String realizarMantenimiento(Dispositivo d) {
        return nombreCompleto + " está realizando mantenimiento en " + d.getModelo();
    }

    // Getters y Setters
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEspecialidad() { return especialidad; }
    // ... (otros Getters y Setters)
}
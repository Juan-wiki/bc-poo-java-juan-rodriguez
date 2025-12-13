package com.tecnofix;

public class Tecnico {
    private final String nombreCompleto;
    private final String cedula; // Atributo clave, no debería cambiar
    private String especialidad;
    private int experienciaAnios;

    public Tecnico(String nombreCompleto, String cedula, String especialidad, int experienciaAnios) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del técnico es obligatorio.");
        }
        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("La cédula del técnico es obligatoria.");
        }

        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        setEspecialidad(especialidad);
        setExperienciaAnios(experienciaAnios);
    }

    public Tecnico(String nombreCompleto, String especialidad) {
        this(nombreCompleto, "Por asignar", especialidad, 0);
    }

    // Método de Negocio (Igual que en Semana 2)
    public String realizarMantenimiento(Dispositivo d) {
        return nombreCompleto + " (" + especialidad + ") está realizando mantenimiento en " + d.getModelo();
    }

    // GETTERS (debes incluir todos)
    public String getNombreCompleto() { return nombreCompleto; }
    public String getEspecialidad() { return especialidad; }
    public int getExperienciaAnios() { return experienciaAnios; }

    public void setExperienciaAnios(int experienciaAnios) {
        if (experienciaAnios < 0) {
            throw new IllegalArgumentException("Los años de experiencia no pueden ser negativos.");
        }
        this.experienciaAnios = experienciaAnios;
    }

    public void setEspecialidad(String especialidad) {
        if (especialidad == null || especialidad.trim().isEmpty()) {
            this.especialidad = "General";
        } else {
            this.especialidad = especialidad;
        }
    }
}
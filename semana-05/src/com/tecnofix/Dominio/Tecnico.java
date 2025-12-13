package com.tecnofix.Dominio;

public class Tecnico {

    protected String nombreCompleto;
    protected final String cedula;
    protected String especialidad;
    protected double salarioBaseMensual;

    public Tecnico(String nombreCompleto, String cedula, String especialidad, double salarioBaseMensual) {
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del técnico es obligatorio.");
        }
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.especialidad = especialidad;
        this.salarioBaseMensual = validarSalario(salarioBaseMensual);
    }

    public void mostrarInfo() {
        System.out.println("Técnico: " + nombreCompleto + " | Especialidad: " + especialidad);
    }

    public double calcularPago() {
        return salarioBaseMensual; // Pago base (sin bonos)
    }

    private double validarSalario(double salario) {
        if (salario <= 0) {
            throw new IllegalArgumentException("El salario base debe ser positivo.");
        }
        return salario;
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public String getEspecialidad() { return especialidad; }

}
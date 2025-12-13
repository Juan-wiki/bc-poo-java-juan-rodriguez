package com.tecnofix.Dominio;

public class TecnicoSenior extends Tecnico {

    private int anosAntiguedad;
    private static final double PORCENTAJE_BONO = 0.10; // 10% de bono

    public TecnicoSenior(String nombreCompleto, String cedula, String especialidad, double salarioBaseMensual, int anosAntiguedad) {
        super(nombreCompleto, cedula, especialidad, salarioBaseMensual);
        this.anosAntiguedad = anosAntiguedad;
    }

    @Override
    public double calcularPago() {
        double bono = this.salarioBaseMensual * PORCENTAJE_BONO * anosAntiguedad;
        return this.salarioBaseMensual + bono;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Nivel: Senior | Años Antigüedad: " + anosAntiguedad);
    }
}
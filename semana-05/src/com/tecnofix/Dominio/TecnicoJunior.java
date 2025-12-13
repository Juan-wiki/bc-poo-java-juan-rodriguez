package com.tecnofix.Dominio;

public class TecnicoJunior extends Tecnico {

    private String programaCapacitacion;
    private static final double BONO_INICIO = 50000.0; // Bono fijo pequeño

    public TecnicoJunior(String nombreCompleto, String cedula, String especialidad, double salarioBaseMensual, String programaCapacitacion) {
        // USO DE super() para llamar al constructor de la clase Padre (Tecnico)
        super(nombreCompleto, cedula, especialidad, salarioBaseMensual);
        this.programaCapacitacion = programaCapacitacion;
    }

    // SOBRESCRITURA DE MÉTODO (Polimorfismo)
    @Override
    public double calcularPago() {

        return this.salarioBaseMensual + BONO_INICIO;
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Nivel: Junior | Capacitación: " + programaCapacitacion);
    }
}
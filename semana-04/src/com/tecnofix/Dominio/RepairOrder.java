package com.tecnofix;

// La importación de ArrayList debe estar si usaste la colección de repuestos en Semana 2

public class RepairOrder {
    private final String codigo;
    private double costoEstimado;

    // private ArrayList<Repuesto> requiredParts; // Si aplicaste la colección de repuestos en la Semana 2

    // CONSTRUCTOR 1: Completo (Recibe todos los objetos y valores)
    public RepairOrder(String codigo, String tipoServicio, double costoEstimado, Cliente cliente, Tecnico tecnico, Dispositivo dispositivo) {
        validarCosto(costoEstimado); // Llama al método que valida costo
        // También se puede validar que los objetos no sean nulos: if (cliente == null) throw...

        this.codigo = codigo;
        this.costoEstimado = costoEstimado;
        // Relaciones
        // this.requiredParts = new ArrayList<>(); // Si aplica
    }

    // CONSTRUCTOR 2: Básico (Sobrecarga - solo lo esencial para abrir una orden)
    public RepairOrder(String codigo, Cliente cliente, Dispositivo dispositivo) {
        // Llama al constructor completo con valores por defecto y un técnico genérico
        this(codigo, "Diagnóstico inicial", 0.0, cliente,
                new Tecnico("Técnico sin asignar", "0000", "General", 0), // Crea un objeto Tecnico por defecto
                dispositivo);
    }

    // MÉTODO PRIVADO AUXILIAR (Ejercicio 1 y 3 - Validación de números positivos)
    private void validarCosto(double costo) {
        if (costo < 0) {
            throw new IllegalArgumentException("El costo estimado no puede ser negativo.");
        }
    }

    // SETTER con Validación (Ej: Costo debe ser positivo)
    public void setCostoEstimado(double costoEstimado) {
        validarCosto(costoEstimado);
        this.costoEstimado = costoEstimado;
    }

    // GETTERS (incluir todos)
    public String getCodigo() { return codigo; }
    public double getCostoEstimado() { return costoEstimado; }

    public boolean getDetalleCompleto() {
        return  true;
    }
    // ...
}
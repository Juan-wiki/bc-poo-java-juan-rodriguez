package com.tecnofix.Dominio;

public class RepairOrder {
    String codigo;
    String nombreCliente;
    String tecnico;
    String tipoServicio;
    String fecha;
    String hora;

    // Constructor
    public RepairOrder(String codigo, String nombreCliente, String tecnico, String tipoServicio, String fecha, String hora) {
        this.codigo = codigo;
        this.nombreCliente = nombreCliente;
        this.tecnico = tecnico;
        this.tipoServicio = tipoServicio;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Método para mostrar detalles
    public void mostrarDetalles() {
        System.out.println("Código de Orden: " + codigo);
        System.out.println("Cliente: " + nombreCliente);
        System.out.println("Técnico: " + tecnico);
        System.out.println("Servicio: " + tipoServicio);
        System.out.println("Fecha: " + fecha);
        System.out.println("Hora: " + hora);
        System.out.println("---------------------------------");
    }
}

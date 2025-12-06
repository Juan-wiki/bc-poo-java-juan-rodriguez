package com.tecnofix.Dominio;

public class Cliente {
    // Atributos
    String nombreCompleto;
    String documento;
    String telefono;
    String correo;

    // Constructor
    public Cliente(String nombreCompleto, String documento, String telefono, String correo) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
    }

    // Metodo para mostrar información
    public void mostrarInfo() {
        System.out.println("Cliente: " + nombreCompleto);
        System.out.println("Documento: " + documento);
        System.out.println("Teléfono: " + telefono);
        System.out.println("Correo: " + correo);
        System.out.println("----------------------");
    }
}

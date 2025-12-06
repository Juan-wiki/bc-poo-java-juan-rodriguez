package com.tecnofix.Dominio;

public class Dispositivo {
    // Atributos
    String tipo;            //
    String marca;           //
    String modelo;          //
    String descripcionFalla; //
    String estado;           //

    // Constructor
    public Dispositivo(String tipo, String marca, String modelo, String descripcionFalla, String estado) {
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.descripcionFalla = descripcionFalla;
        this.estado = estado;
    }

    // Metodo para mostrar información
    public void mostrarInfo() {
        System.out.println(" Dispositivo: " + tipo);
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Falla reportada: " + descripcionFalla);
        System.out.println("Estado actual: " + estado);
        System.out.println("-----------------------------");
    }
}

package com.tecnofix;

public class Cliente {
    // ATRIBUTOS PRIVADOS (Encapsulamiento)
    private String nombreCompleto;
    private String documento;
    private String telefono;
    private String correo;

    // CONSTRUCTOR (Igual)
    public Cliente(String nombreCompleto, String documento, String telefono, String correo) {
        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        this.telefono = telefono;
        this.correo = correo;
    }

    // MÉTODO DE NEGOCIO (Mejora: devuelve una cadena, no solo imprime)
    public String getInfoResumen() {
        return nombreCompleto + " (" + telefono + ")";
    }

    // GETTERS (Permiten LEER los atributos privados)
    public String getNombreCompleto() { return nombreCompleto; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }

    // SETTERS (Permiten MODIFICAR los atributos privados)
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public void setCorreo(String correo) { this.correo = correo; }
    // Nota: Generalmente no permitimos cambiar el nombre o documento después de crear el objeto.
}
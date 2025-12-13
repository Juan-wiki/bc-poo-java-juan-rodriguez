package com.tecnofix.Dominio;

public class Cliente {
    private final String nombreCompleto;
    private final String documento;
    private String telefono;
    private String correo;

    public Cliente(String nombreCompleto, String documento, String telefono, String correo) {

        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (documento == null || documento.trim().isEmpty()) {
            throw new IllegalArgumentException("El documento del cliente es obligatorio.");
        }

        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        setTelefono(telefono);
        setCorreo(correo);
    }

    public Cliente(String nombreCompleto, String documento) {

        this(nombreCompleto, documento, "Sin especificar", "sin-correo@tecnofix.com");
    }

    public String getNombreCompleto() { return nombreCompleto; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }

    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Error: El formato del correo es inválido.");
        }
        this.correo = correo;
    }

    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        }
        this.telefono = telefono;
    }
}
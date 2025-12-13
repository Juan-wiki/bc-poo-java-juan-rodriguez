package com.tecnofix;

public class Cliente {
    // Los atributos clave que no deben cambiar se declaran 'final'
    private final String nombreCompleto;
    private final String documento;
    private String telefono;
    private String correo;

    // CONSTRUCTOR 1: Completo (Usa setters para la validación de teléfono/correo)
    public Cliente(String nombreCompleto, String documento, String telefono, String correo) {
        // Validaciones en el constructor (para campos 'final' o cruciales)
        if (nombreCompleto == null || nombreCompleto.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del cliente es obligatorio.");
        }
        if (documento == null || documento.trim().isEmpty()) {
            throw new IllegalArgumentException("El documento del cliente es obligatorio.");
        }

        this.nombreCompleto = nombreCompleto;
        this.documento = documento;
        setTelefono(telefono); // Llama al setter para validar el formato
        setCorreo(correo);     // Llama al setter para validar el formato
    }

    // CONSTRUCTOR 2: Básico (Sobrecarga - solo nombre y documento)
    public Cliente(String nombreCompleto, String documento) {
        // Llama al constructor completo con valores por defecto
        this(nombreCompleto, documento, "Sin especificar", "sin-correo@tecnofix.com");
    }

    // GETTERS (Solo se muestran los principales, debes incluir todos)
    public String getNombreCompleto() { return nombreCompleto; }
    public String getDocumento() { return documento; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }

    // SETTER con Validación (Ej: Correo debe tener @)
    public void setCorreo(String correo) {
        if (correo == null || !correo.contains("@")) {
            throw new IllegalArgumentException("Error: El formato del correo es inválido.");
        }
        this.correo = correo;
    }

    // SETTER con Validación (Ej: Teléfono no puede ser nulo/vacío)
    public void setTelefono(String telefono) {
        if (telefono == null || telefono.trim().isEmpty()) {
            throw new IllegalArgumentException("El teléfono es obligatorio.");
        }
        this.telefono = telefono;
    }
}
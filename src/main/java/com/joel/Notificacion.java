package com.joel;

public abstract class Notificacion {
    private String destinatario;
    private String mensaje;
    private String fecha;

    public Notificacion(String destinatario, String mensaje, String fecha) {
        this.destinatario = destinatario;
        setMensaje(mensaje);
        this.fecha = fecha;
    }

    public String getDestinatario() {
        return destinatario;
    }

    public String getMensaje() {
        return mensaje;
    }

    public String getFecha() {
        return fecha;
    }

    public void setMensaje(String mensaje) {
        if (mensaje != null && !mensaje.isBlank()) {
            this.mensaje = mensaje;
        } else {
            System.out.println("Error: El mensaje no puede estar vacio.");
        }
    }

    public String mostrarInfo() {
        return "Destinatario: " + destinatario + " - Mensaje: " + mensaje + "\nFecha: " + fecha;
    }

    public abstract boolean enviar();
    public abstract double obtenerCostoEnvio();
    public abstract String getTipoCanal();
}

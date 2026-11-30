package com.joel;

public class NotificacionSMS extends Notificacion {
    private String numeroTelefono;
    private String operadora;

    public NotificacionSMS(String destinatario, String mensaje, String fecha, String numeroTelefono, String operadora) {
        super(destinatario, mensaje, fecha);
        this.numeroTelefono = numeroTelefono;
        this.operadora = operadora;
    }

    public String getNumeroTelefono() {
        return numeroTelefono;
    }

    public void setNumeroTelefono(String numeroTelefono) {
        this.numeroTelefono = numeroTelefono;
    }

    public String getOperadora() {
        return operadora;
    }

    public void setOperadora(String operadora) {
        this.operadora = operadora;
    }

    @Override
    public boolean enviar() {
        return numeroTelefono != null && numeroTelefono.length() == 10;
    }

    @Override
    public double obtenerCostoEnvio() {
        if (getMensaje() == null) {
            return 0.0;
        }
        return (getMensaje().length() / 50) * 0.10;
    }

    @Override
    public String getTipoCanal() {
        return "SMS";
    }
}

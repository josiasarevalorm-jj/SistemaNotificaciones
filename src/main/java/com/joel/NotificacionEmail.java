package com.joel;

public class NotificacionEmail extends Notificacion {
    private String asunto;
    private String emailDestino;

    public NotificacionEmail(String emailDestino, String asunto, String destinatario, String mensaje, String fecha) {
        super(destinatario, mensaje, fecha);
        this.asunto = asunto;
        setEmailDestino(emailDestino);
    }

    public String getAsunto() {
        return asunto;
    }

    public void setAsunto(String asunto) {
        this.asunto = asunto;
    }

    public String getEmailDestino() {
        return emailDestino;
    }

    public void setEmailDestino(String emailDestino) {
        this.emailDestino = emailDestino;
    }

    @Override
    public boolean enviar() {
        return getEmailDestino() != null && getEmailDestino().contains("@");
    }

    @Override
    public double obtenerCostoEnvio() {
        return 0.0;
    }

    @Override
    public String getTipoCanal() {
        return "Email";
    }
}

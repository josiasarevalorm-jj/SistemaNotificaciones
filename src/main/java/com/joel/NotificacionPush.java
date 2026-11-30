package com.joel;

public class NotificacionPush extends Notificacion {
    private String dispositivoId;
    private String app;

    public NotificacionPush(String destinatario, String mensaje, String fecha, String dispositivoId, String app) {
        super(destinatario, mensaje, fecha);
        this.dispositivoId = dispositivoId;
        this.app = app;
    }

    public String getDispositivoId() {
        return dispositivoId;
    }

    public void setDispositivoId(String dispositivoId) {
        this.dispositivoId = dispositivoId;
    }

    public String getApp() {
        return app;
    }

    public void setApp(String app) {
        this.app = app;
    }

    @Override
    public boolean enviar() {
        return true;
    }

    @Override
    public double obtenerCostoEnvio() {
        return 0.0;
    }

    @Override
    public String getTipoCanal() {
        return "Push";
    }
}

package com.joel;

public class Main {
    public static void main(String[] args) {
        // 1. Crear 2 notificaciones de cada tipo usando polimorfismo (tipo Notificacion)
        Notificacion ne1 = new NotificacionEmail("juan@mail.com", "Recordatorio de pago", "Juan", "Su pago esta pendiente", "29/11/2026");
        Notificacion ne2 = new NotificacionEmail("maria_mail.com", "Promocion", "Maria", "Tenemos ofertas para ti", "29/11/2026");

        Notificacion ns1 = new NotificacionSMS("Carlos", "Su codigo de verificacion es 123456 para confirmar su transaccion bancaria.", "29/11/2026", "0998765432", "Claro");
        Notificacion ns2 = new NotificacionSMS("Joel", "Bienvenido", "29/11/2026", "098359845", "Movistar");

        Notificacion np1 = new NotificacionPush("Josefa", "Nueva actualizacion disponible", "29/11/2026", "Device-ABC123", "MiApp");
        Notificacion np2 = new NotificacionPush("Josias", "Tienes una nueva notificacion", "29/11/2026", "Device-XYZ2789", "OtraApp");

        // 2. Enviar individualmente y calcular manualmente exitosos y fallidos
        int aceptados = 0;
        int rechazados = 0;

        if (ne1.enviar()) {
            System.out.println("Notificacion 1 (" + ne1.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 1 (" + ne1.getTipoCanal() + ") fallo");
            rechazados++;
        }

        if (ne2.enviar()) {
            System.out.println("Notificacion 2 (" + ne2.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 2 (" + ne2.getTipoCanal() + ") fallo");
            rechazados++;
        }

        if (ns1.enviar()) {
            System.out.println("Notificacion 3 (" + ns1.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 3 (" + ns1.getTipoCanal() + ") fallo");
            rechazados++;
        }

        if (ns2.enviar()) {
            System.out.println("Notificacion 4 (" + ns2.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 4 (" + ns2.getTipoCanal() + ") fallo");
            rechazados++;
        }

        if (np1.enviar()) {
            System.out.println("Notificacion 5 (" + np1.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 5 (" + np1.getTipoCanal() + ") fallo");
            rechazados++;
        }

        if (np2.enviar()) {
            System.out.println("Notificacion 6 (" + np2.getTipoCanal() + ") enviada con exito");
            aceptados++;
        } else {
            System.out.println("Notificacion 6 (" + np2.getTipoCanal() + ") fallo");
            rechazados++;
        }

        // 3. Mostrar estadisticas y costo total de envio
        System.out.println("\n-------- Estadisticas --------");
        System.out.println("Total notificaciones: " + (aceptados + rechazados));
        System.out.println("Enviadas exitosamente: " + aceptados);
        System.out.println("Falladas: " + rechazados);

        double total = ne1.obtenerCostoEnvio() + ne2.obtenerCostoEnvio() +
                ns1.obtenerCostoEnvio() + ns2.obtenerCostoEnvio() +
                np1.obtenerCostoEnvio() + np2.obtenerCostoEnvio();
        System.out.println("Costo total de envio: $" + total);

        // 4. Mostrar solo las notificaciones con costo > 0 (verificando cada una)
        System.out.println("\n-------- Notificaciones con costo > 0 --------");
        if (ne1.obtenerCostoEnvio() > 0) {
            System.out.println(ne1.mostrarInfo());
            System.out.println("Costo: $" + ne1.obtenerCostoEnvio());
        }
        if (ne2.obtenerCostoEnvio() > 0) {
            System.out.println(ne2.mostrarInfo());
            System.out.println("Costo: $" + ne2.obtenerCostoEnvio());
        }
        if (ns1.obtenerCostoEnvio() > 0) {
            System.out.println(ns1.mostrarInfo());
            System.out.println("Costo: $" + ns1.obtenerCostoEnvio());
        }
        if (ns2.obtenerCostoEnvio() > 0) {
            System.out.println(ns2.mostrarInfo());
            System.out.println("Costo: $" + ns2.obtenerCostoEnvio());
        }
        if (np1.obtenerCostoEnvio() > 0) {
            System.out.println(np1.mostrarInfo());
            System.out.println("Costo: $" + np1.obtenerCostoEnvio());
        }
        if (np2.obtenerCostoEnvio() > 0) {
            System.out.println(np2.mostrarInfo());
            System.out.println("Costo: $" + np2.obtenerCostoEnvio());
        }
    }
}

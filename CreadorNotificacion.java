
abstract class CreadorNotificacion {

    public abstract Notificacion crearNotificacion(String contacto);

    public void enviarNotificacion(String contacto, String mensaje) {
        Notificacion notificacion = crearNotificacion(contacto);
        notificacion.enviar(mensaje);
    }
}

class CreadorNotificacionEmail extends CreadorNotificacion {

    @Override
    public Notificacion crearNotificacion(String email) {
        return new NotificacionEmail(email);
    }
}

class CreadorNotificacionSMS extends CreadorNotificacion {

    @Override
    public Notificacion crearNotificacion(String telefono) {
        return new NotificacionSMS(telefono);
    }
}

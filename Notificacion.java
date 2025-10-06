
interface Notificacion {

    void enviar(String mensaje);
}

class NotificacionEmail implements Notificacion {

    private String email;

    public NotificacionEmail(String email) {
        this.email = email;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando email a " + email + ": " + mensaje);
    }
}

class NotificacionSMS implements Notificacion {

    private String telefono;

    public NotificacionSMS(String telefono) {
        this.telefono = telefono;
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando SMS a " + telefono + ": " + mensaje);
    }
}

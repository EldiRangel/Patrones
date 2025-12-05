package patrones.creacional.factory;

public class NotificacionSMS extends Notificacion {
    public void enviar(String mensaje) {
        System.out.println("SMS enviado: " + mensaje);
    }
}
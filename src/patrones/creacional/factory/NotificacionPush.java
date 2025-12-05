package patrones.creacional.factory;

public class NotificacionPush extends Notificacion {
    public void enviar(String mensaje) {
        System.out.println("Notificacion push enviada: " + mensaje);
    }
}
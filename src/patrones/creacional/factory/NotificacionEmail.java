package patrones.creacional.factory;

public class NotificacionEmail extends Notificacion {
    public void enviar(String mensaje) {
        System.out.println("Email enviado: " + mensaje);
    }
}
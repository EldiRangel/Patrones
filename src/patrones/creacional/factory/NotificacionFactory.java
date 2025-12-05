package patrones.creacional.factory;

public class NotificacionFactory {
    public static Notificacion crearNotificacion(String tipo) {
        if(tipo.equalsIgnoreCase("EMAIL")) {
            return new NotificacionEmail();
        } else if(tipo.equalsIgnoreCase("SMS")) {
            return new NotificacionSMS();
        } else if(tipo.equalsIgnoreCase("PUSH")) {
            return new NotificacionPush();
        }
        throw new IllegalArgumentException("Tipo no valido");
    }
}
package patrones.estructural.facade;

import patrones.creacional.factory.Notificacion;
import patrones.creacional.factory.NotificacionFactory;

public class SistemaEnvio {
    public void procesarEnvio(String idPedido, String direccion, String metodo) {
        System.out.println("\nIniciando proceso de envio...");
        System.out.println("=================================");
        
        double precio = calcularCosto(metodo);
        System.out.println("Costo calculado: $" + precio);
        
        String numeroTracking = generarNumeroTracking();
        System.out.println("Numero de tracking: " + numeroTracking);
        
        System.out.println("Preparando paquete para: " + direccion);
        System.out.println("Metodo seleccionado: " + metodo);
        
        Notificacion notificacion = NotificacionFactory.crearNotificacion("EMAIL");
        notificacion.enviar("Su pedido " + idPedido + " con tracking " + numeroTracking + " ha sido enviado via " + metodo);
        
        System.out.println("Envio procesado exitosamente");
        System.out.println("=================================");
    }
    
    private double calcularCosto(String metodo) {
        switch(metodo) {
            case "Express": return 25.99;
            case "Estandar": return 12.50;
            case "Economico": return 7.99;
            default: return 10.00;
        }
    }
    
    private String generarNumeroTracking() {
        return "TRK" + System.currentTimeMillis();
    }
}
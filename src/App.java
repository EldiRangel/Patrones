import patrones.comportamiento.state.Pedido;
import patrones.creacional.factory.Notificacion;
import patrones.creacional.factory.NotificacionFactory;
import patrones.estructural.facade.SistemaEnvio;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("SISTEMA DE PEDIDOS ");
        
        System.out.println("\n CREANDO PEDIDO ");
        System.out.print("Ingrese ID del pedido: ");
        String idPedido = scanner.nextLine();
        
        System.out.print("Ingrese direccion de entrega: ");
        String direccion = scanner.nextLine();
        
        Pedido pedido = new Pedido(idPedido);
        System.out.println("Pedido creado. Estado: " + pedido.getEstadoActual());
        
        System.out.println("\n PATRON STATE (COMPORTAMIENTO)");
        System.out.println("1. Procesar pedido (Nuevo -> En preparacion)");
        System.out.println("2. Enviar pedido (En preparacion -> Enviado)");
        System.out.println("3. Entregar pedido (Enviado -> Entregado)");
        System.out.print("Seleccione opcion: ");
        int opcion = scanner.nextInt();
        scanner.nextLine();
        
        switch(opcion) {
            case 1:
                pedido.procesar();
                System.out.println("Estado: " + pedido.getEstadoActual());
                break;
            case 2:
                pedido.procesar();
                pedido.procesar();
                System.out.println("Estado: " + pedido.getEstadoActual());
                break;
            case 3:
                pedido.procesar();
                pedido.procesar();
                pedido.procesar();
                System.out.println("Estado: " + pedido.getEstadoActual());
                break;
        }
        
        System.out.println("\n PATRON FACTORY (CREACIONAL)");
        System.out.println("Seleccione tipo de notificacion:");
        System.out.println("1. Email");
        System.out.println("2. SMS");
        System.out.println("3. Push");
        System.out.print("Opcion: ");
        int tipoNotif = scanner.nextInt();
        scanner.nextLine();
        
        String tipo = "";
        switch(tipoNotif) {
            case 1: tipo = "EMAIL"; break;
            case 2: tipo = "SMS"; break;
            case 3: tipo = "PUSH"; break;
        }
        
        System.out.print("Ingrese mensaje de notificacion: ");
        String mensaje = scanner.nextLine();
        
        Notificacion notificacion = NotificacionFactory.crearNotificacion(tipo);
        notificacion.enviar(mensaje);
        
        System.out.println("\n PATRON FACADE (ESTRUCTURAL)");
        System.out.println("Metodos de envio disponibles:");
        System.out.println("1. Express (24 horas)");
        System.out.println("2. Estandar (3-5 dias)");
        System.out.println("3. Economico (7-10 dias)");
        System.out.print("Seleccione metodo: ");
        int metodoOp = scanner.nextInt();
        scanner.nextLine();
        
        String metodo = "";
        switch(metodoOp) {
            case 1: metodo = "Express"; break;
            case 2: metodo = "Estandar"; break;
            case 3: metodo = "Economico"; break;
        }
        
        SistemaEnvio sistemaEnvio = new SistemaEnvio();
        sistemaEnvio.procesarEnvio(idPedido, direccion, metodo);
        
        System.out.println("\n RESUMEN  ");
        System.out.println("Pedido: " + idPedido);
        System.out.println("Estado final: " + pedido.getEstadoActual());
        System.out.println("Direccion: " + direccion);
        System.out.println("Metodo de envio: " + metodo);
        
        scanner.close();
    }
}
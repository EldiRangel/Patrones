package patrones.comportamiento.state;

public interface EstadoPedido {
    void procesar(Pedido pedido);
    String getEstado();
}
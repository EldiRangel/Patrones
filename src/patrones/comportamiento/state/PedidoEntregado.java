package patrones.comportamiento.state;

public class PedidoEntregado implements EstadoPedido {
    public void procesar(Pedido pedido) {
    }
    public String getEstado() { return "ENTREGADO"; }
}
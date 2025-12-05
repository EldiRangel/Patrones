package patrones.comportamiento.state;

public class PedidoEnPreparacion implements EstadoPedido {
    public void procesar(Pedido pedido) {
        pedido.setEstado(new PedidoEnviado());
    }
    public String getEstado() { return "EN_PREPARACION"; }
}
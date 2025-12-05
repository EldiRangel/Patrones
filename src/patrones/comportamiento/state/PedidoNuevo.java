package patrones.comportamiento.state;

public class PedidoNuevo implements EstadoPedido {
    public void procesar(Pedido pedido) {
        pedido.setEstado(new PedidoEnPreparacion());
    }
    public String getEstado() { return "NUEVO"; }
}
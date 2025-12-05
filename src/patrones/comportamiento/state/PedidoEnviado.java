package patrones.comportamiento.state;

public class PedidoEnviado implements EstadoPedido {
    public void procesar(Pedido pedido) {
        pedido.setEstado(new PedidoEntregado());
    }
    public String getEstado() { return "ENVIADO"; }
}
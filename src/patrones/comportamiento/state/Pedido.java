package patrones.comportamiento.state;

public class Pedido {
    private EstadoPedido estado;
    private String id;
    private String fechaCreacion;
    
    public Pedido(String id) {
        this.id = id;
        this.estado = new PedidoNuevo();
        this.fechaCreacion = java.time.LocalDate.now().toString();
    }
    
    public void setEstado(EstadoPedido estado) {
        EstadoPedido estadoAnterior = this.estado;
        this.estado = estado;
        System.out.println("Estado cambiado de " + estadoAnterior.getEstado() + " a " + estado.getEstado());
    }
    
    public void procesar() {
        System.out.print("Procesando pedido " + id + "... ");
        estado.procesar(this);
    }
    
    public String getEstadoActual() {
        return estado.getEstado();
    }
    
    public String getId() {
        return id;
    }
    
    public String getFechaCreacion() {
        return fechaCreacion;
    }
}
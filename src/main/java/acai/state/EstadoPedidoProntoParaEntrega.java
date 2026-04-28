package acai.state;

public class EstadoPedidoProntoParaEntrega extends EstadoPedido {

    private EstadoPedidoProntoParaEntrega() {};
    private static EstadoPedidoProntoParaEntrega instance = new EstadoPedidoProntoParaEntrega();
    public static EstadoPedidoProntoParaEntrega getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Pronto para Entrega";
    }

    @Override
    public boolean entregarPedido(PedidoAcai pedido) {
        pedido.setEstado(EstadoPedidoEntregue.getInstance());
        return true;
    }
    // Poderia ter um cancelamento aqui também, dependendo da regra de negócio
}
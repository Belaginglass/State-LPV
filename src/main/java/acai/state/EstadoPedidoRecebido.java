package acai.state;

public class EstadoPedidoRecebido extends EstadoPedido {

    private EstadoPedidoRecebido() {};
    private static EstadoPedidoRecebido instance = new EstadoPedidoRecebido();
    public static EstadoPedidoRecebido getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Recebido";
    }

    @Override
    public boolean prepararPedido(PedidoAcai pedido) {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        return true;
    }

    @Override
    public boolean cancelarPedido(PedidoAcai pedido) {
        pedido.setEstado(EstadoPedidoCancelado.getInstance());
        return true;
    }
}
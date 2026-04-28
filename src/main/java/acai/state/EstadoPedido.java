package acai.state;

public abstract class EstadoPedido {

    public abstract String getNomeEstado();

    public boolean receberPedido(PedidoAcai pedido) {
        return false; // Por padrão, não pode receber se já está em outro estado
    }

    public boolean prepararPedido(PedidoAcai pedido) {
        return false; // Por padrão, não pode preparar
    }

    public boolean marcarProntoParaEntrega(PedidoAcai pedido) {
        return false; // Por padrão, não pode marcar como pronto
    }

    public boolean entregarPedido(PedidoAcai pedido) {
        return false; // Por padrão, não pode entregar
    }

    public boolean cancelarPedido(PedidoAcai pedido) {
        return false; // Por padrão, não pode cancelar diretamente de qualquer estado
    }
}
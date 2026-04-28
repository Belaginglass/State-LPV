package acai.state;

public class PedidoAcai {

    private String descricao;
    private EstadoPedido estado;

    public PedidoAcai(String descricao) {
        this.descricao = descricao;
        // Estado inicial ao criar um pedido
        this.estado = EstadoPedidoRecebido.getInstance();
    }

    // Métodos para delegar ações ao estado atual
    public boolean receber() {
        return estado.receberPedido(this);
    }

    public boolean preparar() {
        return estado.prepararPedido(this);
    }

    public boolean marcarPronto() {
        return estado.marcarProntoParaEntrega(this);
    }

    public boolean entregar() {
        return estado.entregarPedido(this);
    }

    public boolean cancelar() {
        return estado.cancelarPedido(this);
    }

    // Getters e Setters
    public String getNomeEstadoAtual() {
        return estado.getNomeEstado();
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
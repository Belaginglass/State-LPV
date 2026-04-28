package acai.state;

public class EstadoPedidoEntregue extends EstadoPedido {

    private EstadoPedidoEntregue() {};
    private static EstadoPedidoEntregue instance = new EstadoPedidoEntregue();
    public static EstadoPedidoEntregue getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Entregue";
    }
    // Geralmente, não há transições a partir de um estado final como "Entregue"
}
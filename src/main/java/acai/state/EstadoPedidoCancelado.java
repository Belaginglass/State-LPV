package acai.state;

public class EstadoPedidoCancelado extends EstadoPedido {

    private EstadoPedidoCancelado() {};
    private static EstadoPedidoCancelado instance = new EstadoPedidoCancelado();
    public static EstadoPedidoCancelado getInstance() {
        return instance;
    }

    @Override
    public String getNomeEstado() {
        return "Cancelado";
    }
    // Geralmente, não há transições a partir de um estado final como "Cancelado"
}
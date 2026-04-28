package acai.state;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PedidoAcaiTest {

    PedidoAcai pedido;

    @BeforeEach
    public void setUp() {
        pedido = new PedidoAcai("Sorvete de Chocolate com Cobertura");
    }

    // --- Testes a partir do Estado Recebido ---

    @Test
    public void naoDeveReceberPedidoRecebido() {
        pedido.setEstado(EstadoPedidoRecebido.getInstance());
        assertFalse(pedido.receber()); // Já está recebido
    }

    @Test
    public void devePrepararPedidoRecebido() {
        pedido.setEstado(EstadoPedidoRecebido.getInstance());
        assertTrue(pedido.preparar());
        assertEquals(EstadoPedidoEmPreparo.getInstance(), pedido.getEstado());
    }

    @Test
    public void naoDeveMarcarProntoPedidoRecebido() {
        pedido.setEstado(EstadoPedidoRecebido.getInstance());
        assertFalse(pedido.marcarPronto());
    }

    @Test
    public void naoDeveEntregarPedidoRecebido() {
        pedido.setEstado(EstadoPedidoRecebido.getInstance());
        assertFalse(pedido.entregar());
    }

    @Test
    public void deveCancelarPedidoRecebido() {
        pedido.setEstado(EstadoPedidoRecebido.getInstance());
        assertTrue(pedido.cancelar());
        assertEquals(EstadoPedidoCancelado.getInstance(), pedido.getEstado());
    }

    // --- Testes a partir do Estado Em Preparo ---

    @Test
    public void naoDeveReceberPedidoEmPreparo() {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        assertFalse(pedido.receber());
    }

    @Test
    public void naoDevePrepararPedidoEmPreparo() {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        assertFalse(pedido.preparar()); // Já está em preparo
    }

    @Test
    public void deveMarcarProntoPedidoEmPreparo() {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        assertTrue(pedido.marcarPronto());
        assertEquals(EstadoPedidoProntoParaEntrega.getInstance(), pedido.getEstado());
    }

    @Test
    public void naoDeveEntregarPedidoEmPreparo() {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        assertFalse(pedido.entregar());
    }

    @Test
    public void deveCancelarPedidoEmPreparo() {
        pedido.setEstado(EstadoPedidoEmPreparo.getInstance());
        assertTrue(pedido.cancelar());
        assertEquals(EstadoPedidoCancelado.getInstance(), pedido.getEstado());
    }

    // --- Testes a partir do Estado Pronto Para Entrega ---

    @Test
    public void naoDeveReceberPedidoPronto() {
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        assertFalse(pedido.receber());
    }

    @Test
    public void naoDevePrepararPedidoPronto() {
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        assertFalse(pedido.preparar());
    }

    @Test
    public void naoDeveMarcarProntoPedidoPronto() {
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        assertFalse(pedido.marcarPronto()); // Já está pronto
    }

    @Test
    public void deveEntregarPedidoPronto() {
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        assertTrue(pedido.entregar());
        assertEquals(EstadoPedidoEntregue.getInstance(), pedido.getEstado());
    }

    @Test
    public void naoDeveCancelarPedidoPronto() { // Exemplo: regra de negócio que impede cancelar se já pronto
        pedido.setEstado(EstadoPedidoProntoParaEntrega.getInstance());
        assertFalse(pedido.cancelar());
    }

    // --- Testes a partir do Estado Entregue (Estado Final) ---

    @Test
    public void naoDeveFazerNadaPedidoEntregue() {
        pedido.setEstado(EstadoPedidoEntregue.getInstance());
        assertFalse(pedido.receber());
        assertFalse(pedido.preparar());
        assertFalse(pedido.marcarPronto());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
    }

    // --- Testes a partir do Estado Cancelado (Estado Final) ---

    @Test
    public void naoDeveFazerNadaPedidoCancelado() {
        pedido.setEstado(EstadoPedidoCancelado.getInstance());
        assertFalse(pedido.receber());
        assertFalse(pedido.preparar());
        assertFalse(pedido.marcarPronto());
        assertFalse(pedido.entregar());
        assertFalse(pedido.cancelar());
    }
}
package domain;

public class PagoTrasferencia implements  metodoPago{
    @Override
    public void pagar(Pedido pedido) {
        pedido.pagar();
    }
}

package domain;

public class PagoTarjeta implements  metodoPago{

    @Override
    public void pagar(Pedido pedido) {
        //simula pagar
        pedido.pagar();
    }
}

package domain;

import java.time.LocalDateTime;
import java.time.LocalTime;

public class Pedido {
    private final Long id;
    private final String cliente;
    private final double total;
    private EstadoPedido estado;
    private final LocalDateTime fechaCreacion;

    public Pedido(Long id, String cliente, double total) {
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.estado = EstadoPedido.CREADO;
        this.fechaCreacion = LocalDateTime.now();
    }

    public void pagar()
    {
        if(this.estado == EstadoPedido.PAGADO){
            throw  new IllegalStateException("ya esta pagado");
        }
        this.estado= EstadoPedido.PAGADO;
    }

    public String getCliente() {
        return cliente;
    }

    public Long getId() {
        return id;
    }

    public double getTotal() {
        return total;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }
}

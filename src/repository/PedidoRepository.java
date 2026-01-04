package repository;

import domain.Pedido;

import java.util.Optional;

public interface PedidoRepository {
    Optional<Pedido> findBy (Long id);
    Pedido save (Pedido pedido);
}

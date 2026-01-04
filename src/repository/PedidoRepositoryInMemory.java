package repository;

import domain.Pedido;

import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

public class PedidoRepositoryInMemory implements  PedidoRepository{
    private final Map<Long, Pedido> storage = new ConcurrentHashMap<>();
    @Override
    public Optional<Pedido> findBy(Long id) {
        return Optional.ofNullable(storage.get(id));
    }

    @Override
    public Pedido save(Pedido pedido) {
        storage.put(pedido.getId(),pedido);
        return null;
    }
}

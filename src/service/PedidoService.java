package service;

import domain.Pedido;
import domain.metodoPago;
import repository.PedidoRepository;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class PedidoService {
    private final PedidoRepository repository;
    private final ExecutorService executor = Executors.newFixedThreadPool(4);

    public PedidoService(PedidoRepository repository){
        this.repository=repository;
    }
    public Pedido crearPedido(Long id, String cliente, double total){
        Pedido pedido = new Pedido(id, cliente, total);
        return repository.save(pedido);
    }
    public CompletableFuture<Void> pagarPedido(Long id, metodoPago metodoPago) {
        return CompletableFuture.runAsync(() -> {
            Pedido pedido = repository.findBy(id)
                    .orElseThrow(() -> new RuntimeException("Pedido no existe"));
            metodoPago.pagar(pedido);
        }, executor);
    }
    public Pedido obtenerPedido(Long id) {
        return repository.findBy(id)
                .orElseThrow(() -> new RuntimeException("Pedido no encontrado"));
    }
}

package com.tienda.pedidos.service;

import com.tienda.pedidos.model.Pedido;
import com.tienda.pedidos.producer.PedidoProducer;
import com.tienda.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    // 1. Llamamos al encargado del almacén
    private final PedidoRepository pedidoRepository;
    private final PedidoProducer pedidoProducer; // Añadimos al mensajero

    // 2. Spring nos inyecta el repositorio automáticamente
    public PedidoService(PedidoRepository pedidoRepository, PedidoProducer pedidoProducer) {
        this.pedidoRepository = pedidoRepository;
        this.pedidoProducer = pedidoProducer;
    }

    // 3. Método para procesar la nueva compra
    public Pedido crearPedido(Pedido pedido) {
        // Le asignamos un estado inicial por defecto antes de guardarlo
        pedido.setEstado("PENDIENTE");
        Pedido pedidoGuardado = pedidoRepository.save(pedido);

        // Avisamos a Kafka de la compra
        pedidoProducer.notificarPedidoCreado(pedidoGuardado.getProductoId(), pedidoGuardado.getCantidad());

        return pedidoGuardado;
    }
}
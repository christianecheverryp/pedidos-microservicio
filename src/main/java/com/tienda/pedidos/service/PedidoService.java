package com.tienda.pedidos.service;

import com.tienda.pedidos.model.Pedido;
import com.tienda.pedidos.repository.PedidoRepository;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    // 1. Llamamos al encargado del almacén
    private final PedidoRepository pedidoRepository;

    // 2. Spring nos inyecta el repositorio automáticamente
    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    // 3. Método para procesar la nueva compra
    public Pedido crearPedido(Pedido pedido) {
        // Le asignamos un estado inicial por defecto antes de guardarlo
        pedido.setEstado("PENDIENTE");

        // Le decimos al almacén que lo guarde en la base de datos H2
        return pedidoRepository.save(pedido);
    }
}
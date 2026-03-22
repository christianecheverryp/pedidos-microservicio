package com.tienda.pedidos.controller;

import com.tienda.pedidos.model.Pedido;
import com.tienda.pedidos.service.PedidoService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @PostMapping("/api/pedidos")
    public Pedido realizarPedido(@RequestBody Pedido pedido) {
        return pedidoService.crearPedido(pedido);
    }
}


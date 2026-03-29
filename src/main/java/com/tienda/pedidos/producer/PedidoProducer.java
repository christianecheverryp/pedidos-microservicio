package com.tienda.pedidos.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class PedidoProducer {

    // 1. Llamamos al "Cartero" de Kafka que nos da Spring Boot
    private final KafkaTemplate<String, String> kafkaTemplate;

    public PedidoProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    // 2. Método para enviar una nota al tablón
    public void notificarPedidoCreado(Long productoId, Integer cantidad) {
        // Creamos un JSON manual muy sencillo
        String mensaje = "{\"productoId\":" + productoId + ", \"cantidad\":" + cantidad + "}";

        // Lo enviamos a un topic (sección del tablón) llamado 'pedidos-topic'
        kafkaTemplate.send("pedidos-topic", mensaje);

        System.out.println("Mensaje enviado a Kafka: " + mensaje);
    }
}
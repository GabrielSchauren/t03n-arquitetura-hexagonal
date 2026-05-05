package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.listener;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.awspring.cloud.sqs.annotation.SqsListener;
import org.springframework.stereotype.Component;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.PedidoServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PedidoBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventoSqsDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper.PedidoEventMapper;

@Component
public class PedidoSqsListener {

    private final ObjectMapper objectMapper;
    private final PedidoEventMapper mapper;
    private final PedidoServicePort pedidoService;

    public PedidoSqsListener(ObjectMapper objectMapper,
                             PedidoEventMapper mapper,
                             PedidoServicePort pedidoService) {
        this.objectMapper = objectMapper;
        this.mapper = mapper;
        this.pedidoService = pedidoService;
    }

    @SqsListener(value = "${aws.order-event}")
    public void receberMensagem(String mensagem) {
        try {
            PedidoEventoSqsDTO eventoDTO = objectMapper.readValue(mensagem, PedidoEventoSqsDTO.class);

            PedidoBO pedidoBO = mapper.toPedidoBO(eventoDTO);

            pedidoService.criarPedido(pedidoBO);

            System.out.println("Pedido processado com sucesso via SQS!");
        } catch (Exception e) {
            System.err.println("Erro ao processar mensagem SQS: " + e.getMessage());
        }
    }
}
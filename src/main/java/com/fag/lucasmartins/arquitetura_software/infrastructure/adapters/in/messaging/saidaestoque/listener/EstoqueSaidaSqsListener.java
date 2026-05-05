package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.saidaestoque.listener;

import com.fag.lucasmartins.arquitetura_software.application.ports.in.service.EstoqueServicePort;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.DiminuirEstoqueBO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.entradaestoque.exceptions.ConsumerSQSException;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.saidaestoque.dto.SaidaEstoqueEventDTO;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.saidaestoque.mapper.SaidaEstoqueDTOMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Component
public class EstoqueSaidaSqsListener {

    private static final Logger logger = LoggerFactory.getLogger(EstoqueSaidaSqsListener.class);

    private final EstoqueServicePort estoqueService;

    public EstoqueSaidaSqsListener(EstoqueServicePort estoqueService) {
        this.estoqueService = estoqueService;
    }

    //@SqsListener(value = "${aws.sqs.queue.saida-estoque}")
    public void processarEvento(SaidaEstoqueEventDTO evento) {
        try {
            logger.info("Recebido evento de saída de estoque para o produto {}", evento.getProdutoId());

            DiminuirEstoqueBO comando = SaidaEstoqueDTOMapper.toCommand(evento);
            estoqueService.diminuirEstoque(comando);

            logger.info("Saída de estoque concluída para o produto {}", evento.getProdutoId());
        } catch (Exception e) {
            logger.error("Falha ao processar saída de estoque para o produto {}", evento.getProdutoId(), e);
            throw new ConsumerSQSException(
                    "Erro ao processar saída de estoque para o produto " + evento.getProdutoId(), e);
        }
    }
}
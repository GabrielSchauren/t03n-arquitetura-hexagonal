package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.mapper;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.*;
import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto.PedidoEventoSqsDTO;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class PedidoEventMapper {

    public PedidoBO toPedidoBO(PedidoEventoSqsDTO eventoDTO) {

    
        PessoaBO cliente = new PessoaBO();
        cliente.setId(eventoDTO.getClienteId());

    
        List<PedidoProdutoBO> itensPedido = eventoDTO.getItensPedido() != null
        ? eventoDTO.getItensPedido().stream()
            .map(itemDTO -> {
                ProdutoBO produto = new ProdutoBO();
                produto.setId(itemDTO.getSku());

                PedidoProdutoBO pedidoProduto = new PedidoProdutoBO();
                pedidoProduto.setProduto(produto);
                pedidoProduto.setQuantidade(itemDTO.getQuantidade());

                return pedidoProduto;
            })
            .collect(Collectors.toList())
        : new ArrayList<>();

    
        PedidoBO pedido = new PedidoBO();
        pedido.setPessoa(cliente);
        pedido.setItens(itensPedido);
        pedido.setCep(eventoDTO.getCep());

        return pedido;
    }
}
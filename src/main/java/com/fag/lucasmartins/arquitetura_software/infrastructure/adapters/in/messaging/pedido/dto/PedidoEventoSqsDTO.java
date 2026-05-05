package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.in.messaging.pedido.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class PedidoEventoSqsDTO {

    @JsonProperty("zipCode")
    private String cep;

    @JsonProperty("customerId")
    private Integer clienteId;

    @JsonProperty("orderItems")
    private List<ItemPedidoDTO> itensPedido = new ArrayList<>();

    @JsonProperty("origin")
    private String origem;

    @JsonProperty("occurredAt")
    private Instant dataOcorrencia;

    public static class ItemPedidoDTO {
        private Integer sku;
        private Integer quantidade;

        @JsonProperty("sku")
        public Integer getSku() { return sku; }
        public void setSku(Integer sku) { this.sku = sku; }

        @JsonProperty("amount")
        public Integer getQuantidade() { return quantidade; }
        public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public Integer getClienteId() { return clienteId; }
    public void setClienteId(Integer clienteId) { this.clienteId = clienteId; }

    public List<ItemPedidoDTO> getItensPedido() { return itensPedido; }
    public void setItensPedido(List<ItemPedidoDTO> itensPedido) { this.itensPedido = itensPedido; }

    public String getOrigem() { return origem; }
    public void setOrigem(String origem) { this.origem = origem; }

    public Instant getDataOcorrencia() { return dataOcorrencia; }
    public void setDataOcorrencia(Instant dataOcorrencia) { this.dataOcorrencia = dataOcorrencia; }
}
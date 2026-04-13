package com.fag.lucasmartins.arquitetura_software.application.ports.in.service;

import java.util.UUID;

import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public interface PessoaServicePort {
    
    PessoaBO salvar(PessoaBO PessoaBO);
    PessoaBO buscarPorId(UUID id);
}

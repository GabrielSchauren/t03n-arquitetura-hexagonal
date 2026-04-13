package com.fag.lucasmartins.arquitetura_software.application.ports.out.persistence.h2;

import java.util.UUID;
import java.util.Optional;


import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public interface PessoaRepositoryPort {
    
    PessoaBO salvar(PessoaBO PessoaBO);
    Optional<PessoaBO> buscarPorId(UUID id);
}

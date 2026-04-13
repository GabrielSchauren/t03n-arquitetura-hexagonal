package com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.mapper;

import com.fag.lucasmartins.arquitetura_software.infrastructure.adapters.out.persistence.h2.entity.PessoaEntity;
import com.fag.lucasmartins.arquitetura_software.core.domain.bo.PessoaBO;

public class PessoaMapper {

    private PessoaMapper() {}

    public static PessoaEntity toEntity(PessoaBO pessoaBO) {
        PessoaEntity entity = new PessoaEntity();
        entity.setId(pessoaBO.getId());
        entity.setNome(pessoaBO.getNome());
        entity.setCpf(pessoaBO.getCpf());
        entity.setDataNascimento(pessoaBO.getDataNascimento());
        entity.setEmail(pessoaBO.getEmail());
        entity.setTelefone(pessoaBO.getTelefone());
        return entity;
    }

    public static PessoaBO toBO(PessoaEntity entity) {
        PessoaBO bo = new PessoaBO();
        bo.setId(entity.getId());
        bo.setNome(entity.getNome());
        bo.setCpf(entity.getCpf());
        bo.setDataNascimento(entity.getDataNascimento());
        bo.setEmail(entity.getEmail());
        bo.setTelefone(entity.getTelefone());
        return bo;
    }
}
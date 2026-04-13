package com.fag.lucasmartins.arquitetura_software.core.domain.bo;

import java.util.UUID;
import java.time.LocalDate;
import java.time.Period;
import com.fag.lucasmartins.arquitetura_software.core.domain.exceptions.DomainException;

public class PessoaBO {

    private UUID id;

    private String nome;

    private String cpf;

    private LocalDate dataNascimento;

    private String email;

    private String telefone;

    public PessoaBO() {
        this.id = UUID.randomUUID();
    }


    public void validarCpf(){
        if (this.cpf.matches(".*[a-zA-Z].*")) {
            throw new DomainException("CPF inválido, não pode conter letras");
        }
         String cpfLimpo = this.cpf.replaceAll("[^0-9]", "");
        if (cpfLimpo.length() == 11) {
        }
        else{
            throw new DomainException("CPF inválido, tem que ter 11 caracteres");
        }
    }

    public void maiorIdade(){
        LocalDate hoje = LocalDate.now();
        Integer idade = Period.between(this.dataNascimento,hoje ).getYears();

        if (idade >= 18) {            
        }
        else{
            throw new DomainException("Você não é maior de idade!!!");
        }

    }

    public void validarTelefone(){

        if (this.telefone.matches(".*[a-zA-Z].*")) {
            throw new DomainException("Telefone inválido, não pode conter letras");
        }
         String telefoneLimpo = this.telefone.replaceAll("[^0-9]", "");
        if (telefoneLimpo.length() == 11) {
        }
        else{
            throw new DomainException("Telefone inválido, tem que ter 11 caracteres");
        }

    }

    public void validarEmail(){
        if (this.email == null || this.email.isBlank()){
            throw new DomainException("Email não pode ser vazio");
        }

        String emailRegex = "^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,}$";

        if (!this.email.matches(emailRegex)) {
        throw new DomainException("Email inválido");
        }
    }

    public void validar(){
        validarCpf();
        validarEmail();
        validarTelefone();
        maiorIdade();
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

}

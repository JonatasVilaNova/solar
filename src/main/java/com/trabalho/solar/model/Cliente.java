package com.trabalho.solar.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidade Cliente: mapeada para a tabela "cliente".
 * Atributos privados + getters/setters (encapsulamento).
 */
@Table("cliente")
public class Cliente {

    @Id
    private Long id;
    private String nome;
    private String cpf;
    private String email;
    private String telefone;
    private String cidade;

    public Cliente() {
    }

    public Cliente(String nome, String cpf, String email, String telefone, String cidade) {
        this.nome = nome;
        setCpf(cpf);
        this.email = email;
        this.telefone = telefone;
        this.cidade = cidade;
    }

    /** CPF formatado para exibicao: 000.000.000-00 */
    public String getCpfFormatado() {
        if (cpf == null || cpf.length() != 11) {
            return cpf;
        }
        return cpf.substring(0, 3) + "." + cpf.substring(3, 6) + "." + cpf.substring(6, 9) + "-" + cpf.substring(9);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome == null ? null : nome.trim();
    }

    public String getCpf() {
        return cpf;
    }

    /** Guarda apenas os digitos do CPF (a coluna tem 11 caracteres). */
    public void setCpf(String cpf) {
        this.cpf = cpf == null ? null : cpf.replaceAll("\\D", "");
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

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }
}

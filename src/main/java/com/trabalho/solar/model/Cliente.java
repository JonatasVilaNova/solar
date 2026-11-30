package com.trabalho.solar.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidade Cliente: cada objeto representa uma linha da tabela "cliente".
 *
 * Encapsulamento: os atributos sao private e so podem ser lidos/alterados
 * pelos getters e setters, que podem aplicar regras (ex.: setCpf guarda
 * apenas os digitos).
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

    /** Construtor vazio: usado pelo Spring para criar o objeto a partir do formulario e do banco. */
    public Cliente() {
    }

    /** Sobrecarga de construtor: cria um cliente ja preenchido. */
    public Cliente(String nome, String cpf, String email, String telefone, String cidade) {
        this.nome = limparNome(nome);
        this.cpf = somenteDigitos(cpf);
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

    /**
     * Valida o CPF pelos digitos verificadores (algoritmo oficial da Receita).
     * Regra que pertence ao proprio objeto: o Cliente sabe dizer se o seu CPF e valido.
     */
    public boolean isCpfValido() {
        if (cpf == null || !cpf.matches("\\d{11}") || cpf.chars().distinct().count() == 1) {
            return false;
        }
        return calcularDigito(9) == cpf.charAt(9) - '0'
                && calcularDigito(10) == cpf.charAt(10) - '0';
    }

    private int calcularDigito(int quantidade) {
        int soma = 0;
        for (int i = 0; i < quantidade; i++) {
            soma += (cpf.charAt(i) - '0') * (quantidade + 1 - i);
        }
        int resto = (soma * 10) % 11;
        return resto == 10 ? 0 : resto;
    }

    // Metodos auxiliares privados: detalhe interno da classe, ninguem de fora precisa conhecer.
    private static String somenteDigitos(String valor) {
        return valor == null ? null : valor.replaceAll("\\D", "");
    }

    private static String limparNome(String valor) {
        return valor == null ? null : valor.trim();
    }

    public Long getId() {
        return id;
    }

    /** Necessario para editar: o formulario envia o id do cliente que esta sendo alterado. */
    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = limparNome(nome);
    }

    public String getCpf() {
        return cpf;
    }

    /** Guarda apenas os digitos do CPF (a coluna do banco tem 11 caracteres). */
    public void setCpf(String cpf) {
        this.cpf = somenteDigitos(cpf);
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

    @Override
    public String toString() {
        return "Cliente{id=" + id + ", nome='" + nome + "', cpf='" + getCpfFormatado() + "'}";
    }
}

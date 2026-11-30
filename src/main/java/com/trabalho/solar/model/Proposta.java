package com.trabalho.solar.model;

import java.time.LocalDate;
import java.util.Objects;

import com.trabalho.solar.model.sistema.SistemaSolar;

/**
 * Proposta comercial gerada a partir de uma simulacao.
 *
 * Conceitos de POO:
 *  - Composicao/associacao ("TEM UM"): a Proposta tem um Cliente e tem uma Simulacao.
 *    (Diferente da heranca, que e "E UM": o SistemaHibrido E UM SistemaOnGrid.)
 *  - Objeto imutavel: todos os atributos sao private final e nao ha setters.
 *    Depois de criada, a proposta nao muda.
 *  - Classe final: nao pode ser estendida.
 *  - O construtor valida as regras: nao existe proposta sem cliente, sem simulacao
 *    ou com uma simulacao de outro cliente.
 *
 * Nao e salva no banco: e montada na hora a partir dos dados ja gravados.
 */
public final class Proposta {

    private static final int VALIDADE_DIAS = 15;
    private static final double DESCONTO_A_VISTA = 0.05;   // 5%
    private static final double PERCENTUAL_ENTRADA = 0.30; // 30%
    private static final int PARCELAS = 10;

    private final Cliente cliente;
    private final Simulacao simulacao;
    private final LocalDate dataEmissao;

    public Proposta(Cliente cliente, Simulacao simulacao) {
        this.cliente = Objects.requireNonNull(cliente, "A proposta precisa de um cliente.");
        this.simulacao = Objects.requireNonNull(simulacao, "A proposta precisa de uma simulação.");
        if (!Objects.equals(cliente.getId(), simulacao.getClienteId())) {
            throw new IllegalArgumentException("A simulação não pertence a este cliente.");
        }
        this.dataEmissao = LocalDate.now();
    }

    /** Numero da proposta, ex.: PROP-2026-00004 */
    public String getNumero() {
        return String.format("PROP-%d-%05d", dataEmissao.getYear(), simulacao.getId());
    }

    public LocalDate getValidade() {
        return dataEmissao.plusDays(VALIDADE_DIAS);
    }

    public int getValidadeDias() {
        return VALIDADE_DIAS;
    }

    /** O sistema proposto (tipo abstrato: pode ser On-grid, Hibrido ou Off-grid). */
    public SistemaSolar getSistema() {
        return simulacao.getTipoSistema().getSistema();
    }

    public double getValorTotal() {
        return simulacao.getCustoEstimado();
    }

    public double getValorAVista() {
        return getValorTotal() * (1 - DESCONTO_A_VISTA);
    }

    public double getValorEntrada() {
        return getValorTotal() * PERCENTUAL_ENTRADA;
    }

    public double getValorParcela() {
        return (getValorTotal() - getValorEntrada()) / PARCELAS;
    }

    public int getParcelas() {
        return PARCELAS;
    }

    public int getDescontoAVistaPercentual() {
        return (int) Math.round(DESCONTO_A_VISTA * 100);
    }

    public int getEntradaPercentual() {
        return (int) Math.round(PERCENTUAL_ENTRADA * 100);
    }

    /** Percentual da conta de luz que o sistema elimina. */
    public double getPercentualEconomia() {
        double contaAtual = simulacao.getConsumoMensal() * simulacao.getTarifa();
        return contaAtual > 0 ? simulacao.getEconomiaMensal() / contaAtual * 100 : 0;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Simulacao getSimulacao() {
        return simulacao;
    }

    public LocalDate getDataEmissao() {
        return dataEmissao;
    }

    @Override
    public String toString() {
        return "Proposta{" + getNumero() + ", cliente=" + cliente.getNome() + ", total=R$ " + getValorTotal() + "}";
    }
}

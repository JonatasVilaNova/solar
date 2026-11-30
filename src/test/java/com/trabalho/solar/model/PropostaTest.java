package com.trabalho.solar.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;

import org.junit.jupiter.api.Test;

import com.trabalho.solar.model.sistema.SistemaHibrido;
import com.trabalho.solar.model.sistema.TipoSistema;
import com.trabalho.solar.service.CalculadoraSolar;

/** Testes da Proposta: composicao (tem um Cliente e uma Simulacao) e regras do construtor. */
class PropostaTest {

    private Cliente cliente(long id) {
        Cliente c = new Cliente("Ana", "529.982.247-25", "ana@email.com", "11999999999", "São Paulo");
        c.setId(id);
        return c;
    }

    private Simulacao simulacao(long clienteId) {
        Simulacao s = new Simulacao();
        s.setClienteId(clienteId);
        s.setTipoSistema(TipoSistema.HIBRIDO);
        s.setConsumoMensal(300);
        s.setTarifa(1.0);
        return new CalculadoraSolar().calcular(s);
    }

    @Test
    void composicaoPropostaTemClienteESimulacao() {
        Cliente c = cliente(1);
        Simulacao s = simulacao(1);
        Proposta p = new Proposta(c, s);

        assertEquals(c, p.getCliente());
        assertEquals(s, p.getSimulacao());
        assertTrue(p.getSistema() instanceof SistemaHibrido);
    }

    @Test
    void validadeDe15Dias() {
        Proposta p = new Proposta(cliente(1), simulacao(1));
        assertEquals(LocalDate.now().plusDays(15), p.getValidade());
    }

    @Test
    void condicoesDePagamento() {
        Proposta p = new Proposta(cliente(1), simulacao(1));
        double total = p.getValorTotal();

        assertEquals(total * 0.95, p.getValorAVista(), 0.001);
        assertEquals(total, p.getValorEntrada() + p.getValorParcela() * p.getParcelas(), 0.001);
    }

    @Test
    void naoAceitaSimulacaoDeOutroCliente() {
        assertThrows(IllegalArgumentException.class, () -> new Proposta(cliente(1), simulacao(2)));
    }

    @Test
    void naoAceitaNulos() {
        assertThrows(NullPointerException.class, () -> new Proposta(null, simulacao(1)));
        assertThrows(NullPointerException.class, () -> new Proposta(cliente(1), null));
    }
}

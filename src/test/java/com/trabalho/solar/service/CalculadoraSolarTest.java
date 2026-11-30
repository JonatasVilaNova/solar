package com.trabalho.solar.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.trabalho.solar.model.Simulacao;
import com.trabalho.solar.model.sistema.TipoSistema;

/** Testes da calculadora: nao precisam de banco de dados. */
class CalculadoraSolarTest {

    private final CalculadoraSolar calculadora = new CalculadoraSolar();

    private Simulacao simulacao(TipoSistema tipo) {
        Simulacao s = new Simulacao();
        s.setTipoSistema(tipo);
        s.setConsumoMensal(300);
        s.setTarifa(1.0);
        s.setIrradiacao(5.0);
        s.setPotenciaPainel(550);
        return s;
    }

    @Test
    void dimensionaSistemaOnGrid() {
        Simulacao s = calculadora.calcular(simulacao(TipoSistema.ON_GRID));

        // 300 kWh / 30 = 10 kWh/dia; 10 / (5 x 0,8) = 2,5 kWp; 2500 / 550 = 4,5 -> 5 paineis
        assertEquals(5, s.getQtdPaineis());
        assertEquals(2.75, s.getPotenciaKwp());
        assertEquals(330.0, s.getGeracaoMensal());
        assertEquals(10450.0, s.getCustoEstimado());   // 2,75 x 3800
        assertEquals(250.0, s.getEconomiaMensal());     // (300 - 50 taxa minima) x R$ 1,00
    }

    @Test
    void polimorfismoMudaCustoConformeTipo() {
        double onGrid = calculadora.calcular(simulacao(TipoSistema.ON_GRID)).getCustoEstimado();
        double hibrido = calculadora.calcular(simulacao(TipoSistema.HIBRIDO)).getCustoEstimado();
        double offGrid = calculadora.calcular(simulacao(TipoSistema.OFF_GRID)).getCustoEstimado();

        assertTrue(hibrido > onGrid, "Hibrido deve custar mais (baterias)");
        assertTrue(offGrid > onGrid, "Off-grid deve custar mais (baterias)");
    }

    @Test
    void offGridEconomizaTodoConsumo() {
        Simulacao s = calculadora.calcular(simulacao(TipoSistema.OFF_GRID));
        assertEquals(300.0, s.getEconomiaMensal());
    }

    @Test
    void sobrecargaDeCalcularDaOMesmoResultado() {
        Simulacao completa = calculadora.calcular(simulacao(TipoSistema.ON_GRID));
        Simulacao rapida = calculadora.calcular(TipoSistema.ON_GRID, 300, 1.0);

        assertEquals(completa.getQtdPaineis(), rapida.getQtdPaineis());
        assertEquals(completa.getCustoEstimado(), rapida.getCustoEstimado());
    }

    @Test
    void rejeitaConsumoInvalido() {
        Simulacao s = simulacao(TipoSistema.ON_GRID);
        s.setConsumoMensal(0);
        assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(s));
    }
}

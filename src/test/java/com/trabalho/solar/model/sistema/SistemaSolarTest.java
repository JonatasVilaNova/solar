package com.trabalho.solar.model.sistema;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import org.junit.jupiter.api.Test;

/** Demonstra heranca e polimorfismo da hierarquia SistemaSolar. */
class SistemaSolarTest {

    @Test
    void herancaHibridoEUmOnGridQueEUmSistemaSolar() {
        SistemaSolar hibrido = new SistemaHibrido();

        assertTrue(hibrido instanceof SistemaOnGrid);
        assertTrue(hibrido instanceof SistemaSolar);
    }

    @Test
    void hibridoReaproveitaEconomiaDoOnGrid() {
        double economiaOnGrid = new SistemaOnGrid().economiaMensal(400, 300, 1.0);
        double economiaHibrido = new SistemaHibrido().economiaMensal(400, 300, 1.0);

        // Metodo herdado sem sobrescrever: mesmo resultado
        assertEquals(economiaOnGrid, economiaHibrido);
    }

    @Test
    void polimorfismoMesmaChamadaResultadosDiferentes() {
        // Lista do tipo abstrato com objetos de classes diferentes
        List<SistemaSolar> sistemas = List.of(new SistemaOnGrid(), new SistemaHibrido(), new SistemaOffGrid());

        assertEquals(7600.0, sistemas.get(0).custoInstalacao(2.0), 0.001);           // 2 x 3800
        assertEquals(22600.0, sistemas.get(1).custoInstalacao(2.0), 0.001);          // 7600 + 15000 baterias
        assertEquals(16600.0, sistemas.get(2).custoInstalacao(2.0), 0.001);          // 7600 + 2 x 4500
    }

    @Test
    void eficienciaUsaAsPerdasDeCadaSubclasse() {
        assertEquals(0.80, new SistemaOnGrid().getEficiencia(), 0.0001);
        assertEquals(0.78, new SistemaHibrido().getEficiencia(), 0.0001);
        assertEquals(0.70, new SistemaOffGrid().getEficiencia(), 0.0001);
    }
}

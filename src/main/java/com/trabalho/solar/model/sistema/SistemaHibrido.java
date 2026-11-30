package com.trabalho.solar.model.sistema;

/**
 * Sistema hibrido: conectado a rede (como o On-grid) e com baterias de backup.
 *
 * Heranca em dois niveis: SistemaSolar -> SistemaOnGrid -> SistemaHibrido.
 * Reaproveita economiaMensal() do On-grid (nao reescreve) e sobrescreve
 * apenas o que muda: nome, descricao, perdas e custo adicional.
 *
 * final: nenhuma classe pode herdar de SistemaHibrido.
 */
public final class SistemaHibrido extends SistemaOnGrid {

    /** Banco de baterias de backup (~5 kWh). */
    private static final double CUSTO_BATERIAS = 15000.0;

    @Override
    public String getNome() {
        return "Híbrido";
    }

    @Override
    public String getDescricao() {
        return "Conectado à rede e com baterias: mantém energia durante quedas.";
    }

    @Override
    public double getPerdas() {
        return 0.22;
    }

    @Override
    protected double custoAdicional(double potenciaKwp) {
        return CUSTO_BATERIAS;
    }
}

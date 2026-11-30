package com.trabalho.solar.model.sistema;

/**
 * Sistema hibrido: conectado a rede e com baterias de backup.
 * Herda o calculo de economia do On-grid e sobrescreve custo e perdas.
 */
public class SistemaHibrido extends SistemaOnGrid {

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

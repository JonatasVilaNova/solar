package com.trabalho.solar.model.sistema;

/**
 * Sistema conectado a rede: o excedente vira credito na concessionaria.
 * Continua pagando a taxa minima de disponibilidade (50 kWh, padrao bifasico).
 *
 * Nao e final porque o SistemaHibrido herda dele.
 */
public class SistemaOnGrid extends SistemaSolar {

    private static final double TAXA_DISPONIBILIDADE_KWH = 50.0;

    @Override
    public String getNome() {
        return "On-grid";
    }

    @Override
    public String getDescricao() {
        return "Conectado à rede. Mais barato; o excedente vira crédito na conta.";
    }

    @Override
    public double getPerdas() {
        return 0.20;
    }

    @Override
    protected double custoAdicional(double potenciaKwp) {
        return 0.0;
    }

    @Override
    public double economiaMensal(double geracaoKwh, double consumoKwh, double tarifa) {
        double consumoCompensavel = Math.max(0, consumoKwh - TAXA_DISPONIBILIDADE_KWH);
        return Math.min(geracaoKwh, consumoCompensavel) * tarifa;
    }
}

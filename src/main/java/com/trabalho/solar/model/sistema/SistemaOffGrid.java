package com.trabalho.solar.model.sistema;

/**
 * Sistema isolado da rede: toda a energia vem dos paineis e baterias.
 * Elimina a conta de luz, mas exige um banco de baterias grande.
 *
 * final: nenhuma classe pode herdar de SistemaOffGrid.
 */
public final class SistemaOffGrid extends SistemaSolar {

    /** Baterias dimensionadas proporcionalmente a potencia instalada. */
    private static final double CUSTO_BATERIA_POR_KWP = 4500.0;

    @Override
    public String getNome() {
        return "Off-grid";
    }

    @Override
    public String getDescricao() {
        return "Isolado da rede. Sem conta de luz, mas com custo alto de baterias.";
    }

    @Override
    public double getPerdas() {
        return 0.30;
    }

    @Override
    protected double custoAdicional(double potenciaKwp) {
        return potenciaKwp * CUSTO_BATERIA_POR_KWP;
    }

    @Override
    public double economiaMensal(double geracaoKwh, double consumoKwh, double tarifa) {
        // Sem conexao com a rede nao ha taxa minima: economiza todo o consumo atendido.
        return Math.min(geracaoKwh, consumoKwh) * tarifa;
    }
}

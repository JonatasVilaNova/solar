package com.trabalho.solar.model.sistema;

/**
 * Classe abstrata que representa um tipo de sistema fotovoltaico.
 *
 * Conceitos de POO:
 *  - Abstracao: define o que todo sistema solar tem, sem dizer como cada um calcula.
 *  - Heranca: SistemaOnGrid, SistemaHibrido e SistemaOffGrid estendem esta classe.
 *  - Polimorfismo: a calculadora chama custoInstalacao() e economiaMensal()
 *    sem saber qual subclasse esta usando; cada uma responde do seu jeito.
 */
public abstract class SistemaSolar {

    /** Custo medio de modulos + inversor + instalacao, em R$ por kWp. */
    protected static final double CUSTO_BASE_POR_KWP = 3800.0;

    public abstract String getNome();

    public abstract String getDescricao();

    /** Percentual de perdas do sistema (temperatura, cabos, inversor, baterias...). */
    public abstract double getPerdas();

    /** Custo extra especifico do tipo de sistema (ex.: baterias). */
    protected abstract double custoAdicional(double potenciaKwp);

    /** Quanto o sistema economiza por mes na conta de luz. */
    public abstract double economiaMensal(double geracaoKwh, double consumoKwh, double tarifa);

    /** Metodo concreto (template): mesmo calculo para todos, mudando so a parte adicional. */
    public double custoInstalacao(double potenciaKwp) {
        return potenciaKwp * CUSTO_BASE_POR_KWP + custoAdicional(potenciaKwp);
    }

    public double getEficiencia() {
        return 1.0 - getPerdas();
    }
}

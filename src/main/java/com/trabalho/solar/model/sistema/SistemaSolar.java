package com.trabalho.solar.model.sistema;

/**
 * Classe abstrata que representa um tipo de sistema fotovoltaico.
 *
 * Conceitos de POO:
 *  - Abstracao: define o que todo sistema solar TEM que saber fazer
 *    (perdas, custo adicional, economia), sem dizer COMO cada um faz.
 *    Por ser abstrata, nao da para fazer "new SistemaSolar()".
 *  - Heranca: SistemaOnGrid e SistemaOffGrid estendem esta classe;
 *    SistemaHibrido estende SistemaOnGrid.
 *  - Polimorfismo: a CalculadoraSolar trabalha com uma variavel do tipo
 *    SistemaSolar e chama custoInstalacao()/economiaMensal() sem saber qual
 *    subclasse esta ali. Cada subclasse responde do seu jeito.
 */
public abstract class SistemaSolar {

    /** Custo medio de modulos + inversor + instalacao, em R$ por kWp. Igual para todos os tipos. */
    private static final double CUSTO_BASE_POR_KWP = 3800.0;

    /** Nome exibido na tela. */
    public abstract String getNome();

    /** Descricao curta exibida no formulario. */
    public abstract String getDescricao();

    /** Percentual de perdas do sistema (temperatura, cabos, inversor, baterias...). */
    public abstract double getPerdas();

    /**
     * Custo extra especifico do tipo de sistema (ex.: baterias).
     * protected: so as subclasses precisam implementar/usar; quem esta de fora
     * usa custoInstalacao().
     */
    protected abstract double custoAdicional(double potenciaKwp);

    /** Quanto o sistema economiza por mes na conta de luz. */
    public abstract double economiaMensal(double geracaoKwh, double consumoKwh, double tarifa);

    /**
     * Metodo concreto e final: a formula do custo e a mesma para todos os tipos
     * e nao pode ser sobrescrita; so a parte "adicional" muda (padrao Template Method).
     */
    public final double custoInstalacao(double potenciaKwp) {
        return potenciaKwp * CUSTO_BASE_POR_KWP + custoAdicional(potenciaKwp);
    }

    /** Eficiencia = 1 - perdas. Usa o getPerdas() da subclasse (polimorfismo). */
    public final double getEficiencia() {
        return 1.0 - getPerdas();
    }

    @Override
    public String toString() {
        return getNome();
    }
}

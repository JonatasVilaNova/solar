package com.trabalho.solar.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import com.trabalho.solar.model.sistema.TipoSistema;

/**
 * Uma simulacao de sistema solar feita para um cliente.
 *
 * Encapsulamento:
 *  - Os dados de ENTRADA (consumo, tarifa...) tem setters, porque vem do formulario.
 *  - Os dados de RESULTADO NAO tem setters: so podem ser gravados de uma vez,
 *    pelo metodo registrarResultado(), chamado pela CalculadoraSolar.
 *    Assim ninguem consegue alterar, por exemplo, so o custo e deixar o objeto inconsistente.
 *  - O id tambem nao tem setter: quem define o id e o banco de dados.
 */
@Table("simulacao")
public class Simulacao {

    /** Area aproximada ocupada por um painel, em m². */
    private static final double AREA_POR_PAINEL_M2 = 2.6;

    /** Vida util media de um painel solar, em anos. */
    private static final int VIDA_UTIL_ANOS = 25;

    @Id
    private Long id;
    private Long clienteId;

    // Entradas (com valores padrao)
    private TipoSistema tipoSistema = TipoSistema.ON_GRID;
    private double consumoMensal;      // kWh/mes
    private double tarifa = 0.95;      // R$/kWh
    private double irradiacao = 5.0;   // horas de sol pleno por dia (HSP)
    private int potenciaPainel = 550;  // W por painel

    // Resultados (somente leitura para quem esta fora da classe)
    private int qtdPaineis;
    private double potenciaKwp;
    private double geracaoMensal;
    private double custoEstimado;
    private double economiaMensal;
    private double paybackAnos;
    private LocalDateTime criadaEm;

    public Simulacao() {
    }

    /** Grava todos os resultados do calculo de uma so vez. */
    public void registrarResultado(int qtdPaineis, double potenciaKwp, double geracaoMensal,
            double custoEstimado, double economiaMensal, double paybackAnos) {
        this.qtdPaineis = qtdPaineis;
        this.potenciaKwp = potenciaKwp;
        this.geracaoMensal = geracaoMensal;
        this.custoEstimado = custoEstimado;
        this.economiaMensal = economiaMensal;
        this.paybackAnos = paybackAnos;
        this.criadaEm = LocalDateTime.now();
    }

    // Valores derivados: calculados na hora a partir dos atributos (nao sao gravados no banco).
    public double getAreaNecessaria() {
        return qtdPaineis * AREA_POR_PAINEL_M2;
    }

    public double getEconomiaAnual() {
        return economiaMensal * 12;
    }

    /** Economia acumulada durante a vida util dos paineis menos o investimento. */
    public double getRetorno25Anos() {
        return getEconomiaAnual() * VIDA_UTIL_ANOS - custoEstimado;
    }

    public Long getId() {
        return id;
    }

    public Long getClienteId() {
        return clienteId;
    }

    public void setClienteId(Long clienteId) {
        this.clienteId = clienteId;
    }

    public TipoSistema getTipoSistema() {
        return tipoSistema;
    }

    public void setTipoSistema(TipoSistema tipoSistema) {
        this.tipoSistema = tipoSistema;
    }

    public double getConsumoMensal() {
        return consumoMensal;
    }

    public void setConsumoMensal(double consumoMensal) {
        this.consumoMensal = consumoMensal;
    }

    public double getTarifa() {
        return tarifa;
    }

    public void setTarifa(double tarifa) {
        this.tarifa = tarifa;
    }

    public double getIrradiacao() {
        return irradiacao;
    }

    public void setIrradiacao(double irradiacao) {
        this.irradiacao = irradiacao;
    }

    public int getPotenciaPainel() {
        return potenciaPainel;
    }

    public void setPotenciaPainel(int potenciaPainel) {
        this.potenciaPainel = potenciaPainel;
    }

    public int getQtdPaineis() {
        return qtdPaineis;
    }

    public double getPotenciaKwp() {
        return potenciaKwp;
    }

    public double getGeracaoMensal() {
        return geracaoMensal;
    }

    public double getCustoEstimado() {
        return custoEstimado;
    }

    public double getEconomiaMensal() {
        return economiaMensal;
    }

    public double getPaybackAnos() {
        return paybackAnos;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    @Override
    public String toString() {
        return "Simulacao{id=" + id + ", tipo=" + tipoSistema + ", consumo=" + consumoMensal
                + " kWh, paineis=" + qtdPaineis + ", custo=R$ " + custoEstimado + "}";
    }
}

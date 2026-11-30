package com.trabalho.solar.model;

import java.time.LocalDateTime;

import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

import com.trabalho.solar.model.sistema.TipoSistema;

/**
 * Uma simulacao de sistema solar feita para um cliente.
 * Os campos de entrada vem do formulario; os de resultado sao
 * preenchidos pela CalculadoraSolar.
 */
@Table("simulacao")
public class Simulacao {

    /** Area aproximada ocupada por um painel, em m². */
    public static final double AREA_POR_PAINEL_M2 = 2.6;

    @Id
    private Long id;
    private Long clienteId;

    // Entradas
    private TipoSistema tipoSistema = TipoSistema.ON_GRID;
    private double consumoMensal;      // kWh/mes
    private double tarifa = 0.95;      // R$/kWh
    private double irradiacao = 5.0;   // horas de sol pleno por dia (HSP)
    private int potenciaPainel = 550;  // W por painel

    // Resultados
    private int qtdPaineis;
    private double potenciaKwp;
    private double geracaoMensal;
    private double custoEstimado;
    private double economiaMensal;
    private double paybackAnos;
    private LocalDateTime criadaEm;

    public Simulacao() {
    }

    public double getAreaNecessaria() {
        return qtdPaineis * AREA_POR_PAINEL_M2;
    }

    public double getEconomiaAnual() {
        return economiaMensal * 12;
    }

    /** Economia acumulada em 25 anos (vida util dos paineis) menos o investimento. */
    public double getRetorno25Anos() {
        return getEconomiaAnual() * 25 - custoEstimado;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public void setQtdPaineis(int qtdPaineis) {
        this.qtdPaineis = qtdPaineis;
    }

    public double getPotenciaKwp() {
        return potenciaKwp;
    }

    public void setPotenciaKwp(double potenciaKwp) {
        this.potenciaKwp = potenciaKwp;
    }

    public double getGeracaoMensal() {
        return geracaoMensal;
    }

    public void setGeracaoMensal(double geracaoMensal) {
        this.geracaoMensal = geracaoMensal;
    }

    public double getCustoEstimado() {
        return custoEstimado;
    }

    public void setCustoEstimado(double custoEstimado) {
        this.custoEstimado = custoEstimado;
    }

    public double getEconomiaMensal() {
        return economiaMensal;
    }

    public void setEconomiaMensal(double economiaMensal) {
        this.economiaMensal = economiaMensal;
    }

    public double getPaybackAnos() {
        return paybackAnos;
    }

    public void setPaybackAnos(double paybackAnos) {
        this.paybackAnos = paybackAnos;
    }

    public LocalDateTime getCriadaEm() {
        return criadaEm;
    }

    public void setCriadaEm(LocalDateTime criadaEm) {
        this.criadaEm = criadaEm;
    }
}

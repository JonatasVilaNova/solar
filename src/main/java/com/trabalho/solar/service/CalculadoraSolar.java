package com.trabalho.solar.service;

import org.springframework.stereotype.Service;

import com.trabalho.solar.model.Simulacao;
import com.trabalho.solar.model.sistema.SistemaSolar;

/**
 * Faz o dimensionamento do sistema fotovoltaico.
 *
 * Formulas:
 *   potencia necessaria (kWp) = (consumo mensal / 30) / (HSP x eficiencia)
 *   quantidade de paineis     = arredonda para cima (potencia x 1000 / W do painel)
 *   geracao mensal (kWh)      = potencia real x HSP x 30 x eficiencia
 *   payback (anos)            = custo / (economia mensal x 12)
 *
 * Custo, perdas e economia variam conforme o tipo de sistema (polimorfismo).
 */
@Service
public class CalculadoraSolar {

    private static final int DIAS_MES = 30;

    public Simulacao calcular(Simulacao s) {
        validar(s);

        SistemaSolar sistema = s.getTipoSistema().criar();
        double eficiencia = sistema.getEficiencia();

        double consumoDiario = s.getConsumoMensal() / DIAS_MES;
        double potenciaNecessaria = consumoDiario / (s.getIrradiacao() * eficiencia);

        int paineis = (int) Math.ceil(potenciaNecessaria * 1000 / s.getPotenciaPainel());
        double potenciaReal = paineis * s.getPotenciaPainel() / 1000.0;
        double geracao = potenciaReal * s.getIrradiacao() * DIAS_MES * eficiencia;

        double custo = sistema.custoInstalacao(potenciaReal);
        double economia = sistema.economiaMensal(geracao, s.getConsumoMensal(), s.getTarifa());
        double payback = economia > 0 ? custo / (economia * 12) : 0;

        s.setQtdPaineis(paineis);
        s.setPotenciaKwp(arredondar(potenciaReal));
        s.setGeracaoMensal(arredondar(geracao));
        s.setCustoEstimado(arredondar(custo));
        s.setEconomiaMensal(arredondar(economia));
        s.setPaybackAnos(arredondar(payback));
        return s;
    }

    private void validar(Simulacao s) {
        if (s.getTipoSistema() == null) {
            throw new IllegalArgumentException("Selecione o tipo de sistema.");
        }
        if (s.getConsumoMensal() <= 0) {
            throw new IllegalArgumentException("O consumo mensal deve ser maior que zero.");
        }
        if (s.getTarifa() <= 0) {
            throw new IllegalArgumentException("A tarifa deve ser maior que zero.");
        }
        if (s.getIrradiacao() <= 0) {
            throw new IllegalArgumentException("A irradiação deve ser maior que zero.");
        }
        if (s.getPotenciaPainel() <= 0) {
            throw new IllegalArgumentException("A potência do painel deve ser maior que zero.");
        }
    }

    private double arredondar(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}

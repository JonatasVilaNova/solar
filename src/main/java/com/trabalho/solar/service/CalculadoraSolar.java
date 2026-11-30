package com.trabalho.solar.service;

import org.springframework.stereotype.Service;

import com.trabalho.solar.model.Simulacao;
import com.trabalho.solar.model.sistema.SistemaSolar;
import com.trabalho.solar.model.sistema.TipoSistema;

/**
 * Regra de negocio: dimensiona o sistema fotovoltaico.
 *
 * Formulas:
 *   potencia necessaria (kWp) = (consumo mensal / 30) / (HSP x eficiencia)
 *   quantidade de paineis     = arredonda para cima (potencia x 1000 / W do painel)
 *   geracao mensal (kWh)      = potencia real x HSP x 30 x eficiencia
 *   payback (anos)            = custo / (economia mensal x 12)
 *
 * Polimorfismo: a variavel "sistema" e do tipo abstrato SistemaSolar.
 * Em tempo de execucao ela aponta para um SistemaOnGrid, SistemaHibrido ou
 * SistemaOffGrid, e cada um calcula perdas, custo e economia do seu jeito.
 * Esta classe nao tem nenhum if/switch por tipo de sistema.
 */
@Service
public class CalculadoraSolar {

    private static final int DIAS_MES = 30;
    private static final int MESES_ANO = 12;

    public Simulacao calcular(Simulacao s) {
        validar(s);

        SistemaSolar sistema = s.getTipoSistema().getSistema();
        double eficiencia = sistema.getEficiencia();

        double consumoDiario = s.getConsumoMensal() / DIAS_MES;
        double potenciaNecessaria = consumoDiario / (s.getIrradiacao() * eficiencia);

        int paineis = (int) Math.ceil(potenciaNecessaria * 1000 / s.getPotenciaPainel());
        double potenciaReal = paineis * s.getPotenciaPainel() / 1000.0;
        double geracao = potenciaReal * s.getIrradiacao() * DIAS_MES * eficiencia;

        double custo = sistema.custoInstalacao(potenciaReal);
        double economia = sistema.economiaMensal(geracao, s.getConsumoMensal(), s.getTarifa());
        double payback = economia > 0 ? custo / (economia * MESES_ANO) : 0;

        s.registrarResultado(paineis, arredondar(potenciaReal), arredondar(geracao),
                arredondar(custo), arredondar(economia), arredondar(payback));
        return s;
    }

    /**
     * SOBRECARGA: mesmo nome "calcular", parametros diferentes.
     * Versao rapida: so com tipo, consumo e tarifa; usa os valores padrao
     * de irradiacao (5 h) e painel (550 W) e reaproveita o metodo principal.
     */
    public Simulacao calcular(TipoSistema tipo, double consumoMensal, double tarifa) {
        Simulacao s = new Simulacao();
        s.setTipoSistema(tipo);
        s.setConsumoMensal(consumoMensal);
        s.setTarifa(tarifa);
        return calcular(s);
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

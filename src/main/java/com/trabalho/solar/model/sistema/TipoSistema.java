package com.trabalho.solar.model.sistema;

import java.util.function.Supplier;

/**
 * Enum que liga o valor salvo no banco a classe concreta de SistemaSolar.
 * Funciona como uma pequena "fabrica" de objetos.
 */
public enum TipoSistema {

    ON_GRID(SistemaOnGrid::new),
    HIBRIDO(SistemaHibrido::new),
    OFF_GRID(SistemaOffGrid::new);

    private final Supplier<SistemaSolar> fabrica;

    TipoSistema(Supplier<SistemaSolar> fabrica) {
        this.fabrica = fabrica;
    }

    public SistemaSolar criar() {
        return fabrica.get();
    }

    public String getNome() {
        return criar().getNome();
    }

    public String getDescricao() {
        return criar().getDescricao();
    }
}

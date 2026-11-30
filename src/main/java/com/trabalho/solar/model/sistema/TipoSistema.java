package com.trabalho.solar.model.sistema;

/**
 * Enum com os tipos de sistema disponiveis.
 *
 * O banco guarda so o nome da constante (ex.: "ON_GRID"); cada constante
 * guarda o objeto SistemaSolar correspondente. Como os sistemas nao tem
 * estado (so regras), uma unica instancia por tipo e suficiente.
 */
public enum TipoSistema {

    ON_GRID(new SistemaOnGrid()),
    HIBRIDO(new SistemaHibrido()),
    OFF_GRID(new SistemaOffGrid());

    private final SistemaSolar sistema;

    TipoSistema(SistemaSolar sistema) {
        this.sistema = sistema;
    }

    /** Retorna o objeto do sistema. O tipo declarado e a classe abstrata (polimorfismo). */
    public SistemaSolar getSistema() {
        return sistema;
    }

    public String getNome() {
        return sistema.getNome();
    }

    public String getDescricao() {
        return sistema.getDescricao();
    }
}

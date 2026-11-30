package com.trabalho.solar.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

/** Testes do encapsulamento e das regras do Cliente. */
class ClienteTest {

    @Test
    void setCpfGuardaSoOsDigitos() {
        Cliente c = new Cliente();
        c.setCpf("529.982.247-25");

        assertEquals("52998224725", c.getCpf());
        assertEquals("529.982.247-25", c.getCpfFormatado());
    }

    @Test
    void construtorCompletoTambemNormaliza() {
        Cliente c = new Cliente("  Ana  ", "529.982.247-25", null, null, null);

        assertEquals("Ana", c.getNome());
        assertEquals("52998224725", c.getCpf());
    }

    @Test
    void cpfValido() {
        Cliente c = new Cliente();
        c.setCpf("529.982.247-25");
        assertTrue(c.isCpfValido());
    }

    @Test
    void cpfComDigitoErradoOuRepetidoEInvalido() {
        Cliente c = new Cliente();

        c.setCpf("529.982.247-26");
        assertFalse(c.isCpfValido());

        c.setCpf("111.111.111-11");
        assertFalse(c.isCpfValido());

        c.setCpf("123");
        assertFalse(c.isCpfValido());
    }
}

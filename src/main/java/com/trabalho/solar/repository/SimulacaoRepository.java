package com.trabalho.solar.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.trabalho.solar.model.Simulacao;

public interface SimulacaoRepository extends ListCrudRepository<Simulacao, Long> {

    List<Simulacao> findByClienteIdOrderByIdDesc(Long clienteId);

    List<Simulacao> findAllByOrderByIdDesc();
}

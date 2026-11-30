package com.trabalho.solar.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.trabalho.solar.model.Cliente;

/**
 * Interface de acesso aos dados de Cliente.
 * O Spring cria a implementacao automaticamente (inclusive das consultas pelo nome do metodo).
 */
public interface ClienteRepository extends ListCrudRepository<Cliente, Long> {

    List<Cliente> findAllByOrderByNomeAsc();

    List<Cliente> findByCpf(String cpf);
}

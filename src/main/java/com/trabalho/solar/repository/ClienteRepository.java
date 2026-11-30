package com.trabalho.solar.repository;

import java.util.List;

import org.springframework.data.repository.ListCrudRepository;

import com.trabalho.solar.model.Cliente;

public interface ClienteRepository extends ListCrudRepository<Cliente, Long> {

    List<Cliente> findAllByOrderByNomeAsc();
}

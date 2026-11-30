package com.trabalho.solar.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.trabalho.solar.repository.ClienteRepository;
import com.trabalho.solar.repository.SimulacaoRepository;

@Controller
public class MenuController {

    private final ClienteRepository clientes;
    private final SimulacaoRepository simulacoes;

    public MenuController(ClienteRepository clientes, SimulacaoRepository simulacoes) {
        this.clientes = clientes;
        this.simulacoes = simulacoes;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("totalClientes", clientes.count());
        model.addAttribute("totalSimulacoes", simulacoes.count());
        return "index";
    }
}

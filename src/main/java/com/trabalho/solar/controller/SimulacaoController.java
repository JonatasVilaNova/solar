package com.trabalho.solar.controller;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.trabalho.solar.model.Cliente;
import com.trabalho.solar.model.Proposta;
import com.trabalho.solar.model.Simulacao;
import com.trabalho.solar.model.sistema.TipoSistema;
import com.trabalho.solar.repository.ClienteRepository;
import com.trabalho.solar.repository.SimulacaoRepository;
import com.trabalho.solar.service.CalculadoraSolar;

@Controller
@RequestMapping("/simulacoes")
public class SimulacaoController {

    private final SimulacaoRepository simulacoes;
    private final ClienteRepository clientes;
    private final CalculadoraSolar calculadora;

    public SimulacaoController(SimulacaoRepository simulacoes, ClienteRepository clientes,
            CalculadoraSolar calculadora) {
        this.simulacoes = simulacoes;
        this.clientes = clientes;
        this.calculadora = calculadora;
    }

    @GetMapping
    public String listar(Model model) {
        Map<Long, Cliente> porId = clientes.findAll().stream()
                .collect(Collectors.toMap(Cliente::getId, Function.identity()));
        model.addAttribute("simulacoes", simulacoes.findAllByOrderByIdDesc());
        model.addAttribute("clientesPorId", porId);
        return "simulacoes/lista";
    }

    @GetMapping("/nova")
    public String nova(@RequestParam(required = false) Long clienteId, Model model) {
        Simulacao s = new Simulacao();
        s.setClienteId(clienteId);
        return formulario(s, model);
    }

    @PostMapping("/calcular")
    public String calcular(@ModelAttribute Simulacao simulacao, BindingResult binding, Model model,
            RedirectAttributes redirect) {
        if (binding.hasErrors()) {
            model.addAttribute("erro", "Preencha todos os campos com valores numéricos válidos.");
            return formulario(simulacao, model);
        }
        if (simulacao.getClienteId() == null || !clientes.existsById(simulacao.getClienteId())) {
            model.addAttribute("erro", "Selecione um cliente.");
            return formulario(simulacao, model);
        }
        try {
            calculadora.calcular(simulacao);
        } catch (IllegalArgumentException e) {
            model.addAttribute("erro", e.getMessage());
            return formulario(simulacao, model);
        }
        Simulacao salva = simulacoes.save(simulacao);
        redirect.addFlashAttribute("mensagem", "Simulação calculada e salva.");
        return "redirect:/simulacoes/" + salva.getId();
    }

    @GetMapping("/{id}")
    public String resultado(@PathVariable Long id, Model model) {
        Simulacao s = simulacoes.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Simulação não encontrada"));
        model.addAttribute("simulacao", s);
        model.addAttribute("sistema", s.getTipoSistema().getSistema());
        model.addAttribute("cliente", clientes.findById(s.getClienteId()).orElse(null));
        return "simulacoes/resultado";
    }

    @GetMapping("/{id}/proposta")
    public String proposta(@PathVariable Long id, Model model) {
        Simulacao s = simulacoes.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Simulação não encontrada"));
        Cliente c = clientes.findById(s.getClienteId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
        model.addAttribute("proposta", new Proposta(c, s));
        return "simulacoes/proposta";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        simulacoes.deleteById(id);
        redirect.addFlashAttribute("mensagem", "Simulação excluída.");
        return "redirect:/simulacoes";
    }

    private String formulario(Simulacao s, Model model) {
        model.addAttribute("simulacao", s);
        model.addAttribute("clientes", clientes.findAllByOrderByNomeAsc());
        model.addAttribute("tipos", TipoSistema.values());
        return "simulacoes/form";
    }
}

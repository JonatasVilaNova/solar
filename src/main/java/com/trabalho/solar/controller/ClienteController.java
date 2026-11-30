package com.trabalho.solar.controller;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.trabalho.solar.model.Cliente;
import com.trabalho.solar.repository.ClienteRepository;
import com.trabalho.solar.repository.SimulacaoRepository;

@Controller
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clientes;
    private final SimulacaoRepository simulacoes;

    public ClienteController(ClienteRepository clientes, SimulacaoRepository simulacoes) {
        this.clientes = clientes;
        this.simulacoes = simulacoes;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("clientes", clientes.findAllByOrderByNomeAsc());
        return "clientes/lista";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("cliente", new Cliente());
        return "clientes/form";
    }

    @GetMapping("/{id}")
    public String detalhes(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", buscar(id));
        model.addAttribute("simulacoes", simulacoes.findByClienteIdOrderByIdDesc(id));
        return "clientes/detalhes";
    }

    @GetMapping("/{id}/editar")
    public String editar(@PathVariable Long id, Model model) {
        model.addAttribute("cliente", buscar(id));
        return "clientes/form";
    }

    @PostMapping("/salvar")
    public String salvar(@ModelAttribute Cliente cliente, BindingResult binding, Model model,
            RedirectAttributes redirect) {
        if (cliente.getId() != null && !clientes.existsById(cliente.getId())) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado");
        }
        String erro = binding.hasErrors() ? "Verifique os dados informados." : validar(cliente);
        if (erro != null) {
            model.addAttribute("erro", erro);
            return "clientes/form";
        }
        clientes.save(cliente);
        redirect.addFlashAttribute("mensagem", "Cliente salvo com sucesso.");
        return "redirect:/clientes";
    }

    @PostMapping("/{id}/excluir")
    public String excluir(@PathVariable Long id, RedirectAttributes redirect) {
        clientes.deleteById(id);
        redirect.addFlashAttribute("mensagem", "Cliente excluído.");
        return "redirect:/clientes";
    }

    private Cliente buscar(Long id) {
        return clientes.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente não encontrado"));
    }

    private String validar(Cliente c) {
        if (c.getNome() == null || c.getNome().isBlank()) {
            return "Informe o nome.";
        }
        if (c.getNome().length() > 50) {
            return "O nome deve ter no máximo 50 caracteres.";
        }
        if (c.getCpf() == null || c.getCpf().length() != 11) {
            return "O CPF deve ter 11 dígitos.";
        }
        if (!c.isCpfValido()) {
            return "CPF inválido.";
        }
        boolean cpfDeOutroCliente = clientes.findByCpf(c.getCpf()).stream()
                .anyMatch(existente -> !existente.getId().equals(c.getId()));
        if (cpfDeOutroCliente) {
            return "Já existe um cliente cadastrado com este CPF.";
        }
        return null;
    }
}

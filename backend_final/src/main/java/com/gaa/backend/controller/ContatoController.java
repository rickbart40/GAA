package com.gaa.backend.controller;

/**
 * Controller responsável pelo gerenciamento de recursos da API.
 */


import com.gaa.backend.model.Contato;
import com.gaa.backend.service.ContatoService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/contatos")
public class ContatoController {

    private final ContatoService contatoService;

    public ContatoController(ContatoService contatoService) {
        this.contatoService = contatoService;
    }

    @GetMapping
    public List<Contato> listarTodos() {
        return contatoService.listarTodos();
    }

    @GetMapping("/{id}")
    public Contato buscarPorId(@PathVariable Long id) {
        return contatoService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Contato salvar(@RequestBody Contato contato) {
        return contatoService.salvar(contato);
    }

    @PutMapping("/{id}")
    public Contato atualizar(
            @PathVariable Long id,
            @RequestBody Contato contato
    ) {
        return contatoService.atualizar(id, contato);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        contatoService.deletar(id);
    }
}
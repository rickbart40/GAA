package com.gaa.backend.controller;

/**
 * Controller responsável pelo gerenciamento de recursos da API.
 */


import com.gaa.backend.model.Disponibilidade;
import com.gaa.backend.service.DisponibilidadeService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/disponibilidades")
public class DisponibilidadeController {

    private final DisponibilidadeService disponibilidadeService;

    public DisponibilidadeController(DisponibilidadeService disponibilidadeService) {
        this.disponibilidadeService = disponibilidadeService;
    }

    @GetMapping
    public List<Disponibilidade> listarTodos() {
        return disponibilidadeService.listarTodos();
    }

    @GetMapping("/{id}")
    public Disponibilidade buscarPorId(@PathVariable Long id) {
        return disponibilidadeService.buscarPorId(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Disponibilidade salvar(@RequestBody Disponibilidade disponibilidade) {
        return disponibilidadeService.salvar(disponibilidade);
    }

    @PutMapping("/{id}")
    public Disponibilidade atualizar(
            @PathVariable Long id,
            @RequestBody Disponibilidade disponibilidade
    ) {
        return disponibilidadeService.atualizar(id, disponibilidade);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deletar(@PathVariable Long id) {
        disponibilidadeService.deletar(id);
    }
}
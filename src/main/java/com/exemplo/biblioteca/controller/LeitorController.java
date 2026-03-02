package com.exemplo.biblioteca.controller;

import com.exemplo.biblioteca.model.Leitor;
import com.exemplo.biblioteca.service.LeitorService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/leitores")
public class LeitorController {

    private final LeitorService leitorService;

    public LeitorController(LeitorService leitorService) {
        this.leitorService = leitorService;
    }

    @GetMapping
    public List<Leitor> listarTodos() {
        return leitorService.listarTodos();
    }

    @GetMapping("/{id}")
    public Leitor buscarPorId(@PathVariable Long id) {
        return leitorService.buscarPorId(id);
    }

    @GetMapping("/buscar")
    public List<Leitor> buscarPorNome(@RequestParam String nome) {
        return leitorService.buscarPorNome(nome);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Leitor cadastrar(@RequestBody Leitor leitor) {
        return leitorService.cadastrarLeitor(leitor);
    }

    @PutMapping("/{id}")
    public Leitor atualizar(@PathVariable Long id, @RequestBody Leitor leitor) {
        return leitorService.atualizarLeitor(id, leitor);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remover(@PathVariable Long id) {
        leitorService.remover(id);
    }
}

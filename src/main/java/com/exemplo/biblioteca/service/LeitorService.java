package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Leitor;
import com.exemplo.biblioteca.repository.LeitorRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class LeitorService {

    private final LeitorRepository leitorRepository;

    public LeitorService(LeitorRepository leitorRepository) {
        this.leitorRepository = leitorRepository;
    }

    public Leitor cadastrarLeitor(Leitor leitor) {
        validarLeitor(leitor);
        if (leitor.getAtivo() == null) {
            leitor.setAtivo(true);
        }
        return leitorRepository.save(leitor);
    }

    public Leitor atualizarLeitor(Long id, Leitor leitorAtualizado) {
        Leitor existente = buscarPorId(id);
        leitorAtualizado.setId(existente.getId());
        if (leitorAtualizado.getAtivo() == null) {
            leitorAtualizado.setAtivo(existente.getAtivo());
        }
        validarLeitor(leitorAtualizado);
        return leitorRepository.save(leitorAtualizado);
    }

    public List<Leitor> listarTodos() {
        return leitorRepository.findAll();
    }

    public Leitor buscarPorId(Long id) {
        return leitorRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Leitor não encontrado"));
    }

    public List<Leitor> buscarPorNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Parâmetro nome é obrigatório");
        }
        return leitorRepository.findByNome(nome);
    }

    public void remover(Long id) {
        buscarPorId(id);
        leitorRepository.deleteById(id);
    }

    private void validarLeitor(Leitor leitor) {
        if (leitor.getNome() == null || leitor.getNome().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Nome do leitor não pode ser vazio");
        }
        if (leitor.getEmail() == null || leitor.getEmail().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "E-mail do leitor é obrigatório");
        }
    }
}

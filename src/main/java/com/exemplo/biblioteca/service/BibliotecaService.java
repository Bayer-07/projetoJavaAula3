package com.exemplo.biblioteca.service;

import com.exemplo.biblioteca.model.Livro;
import com.exemplo.biblioteca.repository.BibliotecaRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.NOT_FOUND;

@Service
public class BibliotecaService {

    private final BibliotecaRepository bibliotecaRepository;
    private final LeitorService leitorService;

    public BibliotecaService(BibliotecaRepository bibliotecaRepository, LeitorService leitorService) {
        this.bibliotecaRepository = bibliotecaRepository;
        this.leitorService = leitorService;
    }

    public Livro cadastrarLivro(Livro livro) {
        validarLivro(livro);
        if (livro.getDisponivel() == null) {
            livro.setDisponivel(true);
        }
        gerenciarAssociacaoLeitor(livro);
        return bibliotecaRepository.save(livro);
    }

    public Livro atualizarLivro(Long id, Livro livroAtualizado) {
        Livro existente = buscarPorId(id);
        livroAtualizado.setId(id);
        if (livroAtualizado.getDisponivel() == null) {
            livroAtualizado.setDisponivel(existente.getDisponivel());
        }
        if (livroAtualizado.getLeitorId() == null) {
            livroAtualizado.setLeitorId(existente.getLeitorId());
        }
        validarLivro(livroAtualizado);
        gerenciarAssociacaoLeitor(livroAtualizado);
        return bibliotecaRepository.save(livroAtualizado);
    }

    public List<Livro> listarTodos() {
        return bibliotecaRepository.findAll();
    }

    public Livro buscarPorId(Long id) {
        return bibliotecaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(NOT_FOUND, "Livro não encontrado"));
    }

    public List<Livro> buscarPorTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Parâmetro título é obrigatório");
        }
        return bibliotecaRepository.findByTitulo(titulo);
    }

    public List<Livro> buscarPorAutor(String autor) {
        if (autor == null || autor.isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Parâmetro autor é obrigatório");
        }
        return bibliotecaRepository.findByAutor(autor);
    }

    public List<Livro> listarPorDisponibilidade(boolean disponivel) {
        return bibliotecaRepository.findByDisponibilidade(disponivel);
    }

    public List<Livro> listarPorLeitor(Long leitorId) {
        leitorService.buscarPorId(leitorId);
        return bibliotecaRepository.findByLeitorId(leitorId);
    }

    public void removerLivro(Long id) {
        buscarPorId(id);
        bibliotecaRepository.deleteById(id);
    }

    public Livro emprestarLivro(Long id, Long leitorId) {
        if (leitorId == null) {
            throw new ResponseStatusException(BAD_REQUEST, "Leitor obrigatório para empréstimo");
        }
        leitorService.buscarPorId(leitorId);
        Livro livro = buscarPorId(id);
        if (!Boolean.TRUE.equals(livro.getDisponivel())) {
            throw new ResponseStatusException(BAD_REQUEST, "Livro já está emprestado");
        }
        livro.setDisponivel(false);
        livro.setLeitorId(leitorId);
        return bibliotecaRepository.save(livro);
    }

    public Livro devolverLivro(Long id) {
        Livro livro = buscarPorId(id);
        if (Boolean.TRUE.equals(livro.getDisponivel())) {
            throw new ResponseStatusException(BAD_REQUEST, "Livro já está disponível");
        }
        livro.setDisponivel(true);
        livro.setLeitorId(null);
        return bibliotecaRepository.save(livro);
    }

    private void validarLivro(Livro livro) {
        if (livro.getTitulo() == null || livro.getTitulo().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Título do livro não pode ser vazio");
        }
        if (livro.getAnoPublicacao() == null || livro.getAnoPublicacao() <= 1500) {
            throw new ResponseStatusException(BAD_REQUEST, "Ano de publicação deve ser maior que 1500");
        }
        if (livro.getAutor() == null || livro.getAutor().isBlank()) {
            throw new ResponseStatusException(BAD_REQUEST, "Autor do livro é obrigatório");
        }
    }

    private void gerenciarAssociacaoLeitor(Livro livro) {
        if (Boolean.TRUE.equals(livro.getDisponivel())) {
            livro.setLeitorId(null);
            return;
        }

        Long leitorId = livro.getLeitorId();
        if (leitorId == null) {
            throw new ResponseStatusException(BAD_REQUEST, "Livro indisponível precisa estar associado a um leitor");
        }
        leitorService.buscarPorId(leitorId);
    }
}

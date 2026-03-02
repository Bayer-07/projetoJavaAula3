package com.exemplo.biblioteca.repository;

import com.exemplo.biblioteca.model.Leitor;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class LeitorRepository {

    private final List<Leitor> leitores = new ArrayList<>();
    private final AtomicLong sequence = new AtomicLong(0);

    public LeitorRepository() {
        save(new Leitor(null, "Ana Silva", "ana.silva@example.com", "+55 11 99999-1111", true));
        save(new Leitor(null, "Bruno Souza", "bruno.souza@example.com", "+55 11 99999-2222", true));
    }

    public Leitor save(Leitor leitor) {
        if (leitor.getId() == null) {
            leitor.setId(sequence.incrementAndGet());
            if (leitor.getAtivo() == null) {
                leitor.setAtivo(true);
            }
            leitores.add(leitor);
            return leitor;
        }

        deleteById(leitor.getId());
        leitores.add(leitor);
        return leitor;
    }

    public List<Leitor> findAll() {
        return new ArrayList<>(leitores);
    }

    public Optional<Leitor> findById(Long id) {
        return leitores.stream()
                .filter(leitor -> leitor.getId().equals(id))
                .findFirst();
    }

    public List<Leitor> findByNome(String nome) {
        String termo = nome.toLowerCase();
        return leitores.stream()
                .filter(leitor -> leitor.getNome() != null && leitor.getNome().toLowerCase().contains(termo))
                .toList();
    }

    public void deleteById(Long id) {
        leitores.removeIf(leitor -> leitor.getId().equals(id));
    }
}

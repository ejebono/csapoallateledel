package com.example.Szakdolgozat.service;

import com.example.Szakdolgozat.model.Termek;
import com.example.Szakdolgozat.repository.TermekRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TermekService {

    private final TermekRepository termekRepository;

    public TermekService(TermekRepository termekRepository) {
        this.termekRepository = termekRepository;
    }

    public List<Termek> getTermekekBySzuro(String faj, String kategoria) {
        boolean vanFaj = faj != null && !faj.trim().isEmpty();
        boolean vanKategoria = kategoria != null && !kategoria.trim().isEmpty();

        if (vanFaj && vanKategoria) {
            return termekRepository.findByFajtaAndTipus(faj, kategoria);
        } else if (vanFaj) {
            return termekRepository.findByFajta(faj);
        } else if (vanKategoria) {
            return termekRepository.findByTipus(kategoria);
        } else {
            return termekRepository.findAll();
        }
    }
    public Termek getTermekById(Long id) {
        return termekRepository.findById(id).orElse(null);
    }
}
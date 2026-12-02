package com.example.Szakdolgozat.service;

import com.example.Szakdolgozat.model.Fiok;
import com.example.Szakdolgozat.repository.FiokRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class FiokService {

    private final FiokRepository fiokRepository;

    public FiokService(FiokRepository fiokRepository) {
        this.fiokRepository = fiokRepository;
    }
    public boolean regisztracio(String email, String jelszo) {
        Optional<Fiok> letezoFiok = fiokRepository.findByEmail(email);

        if (letezoFiok.isPresent()) {
            return false;
        }

        Fiok ujFiok = new Fiok(email, jelszo);
        fiokRepository.save(ujFiok);
        return true;
    }
    public boolean bejelentkezes(String email, String jelszo) {
        Optional<Fiok> fiok = fiokRepository.findByEmail(email);

        if (fiok.isPresent() && fiok.get().getJelszo().equals(jelszo)) {
            return true;
        }

        return false;
    }
}

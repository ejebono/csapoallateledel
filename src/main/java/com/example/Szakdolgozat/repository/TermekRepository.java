package com.example.Szakdolgozat.repository;

import com.example.Szakdolgozat.model.Termek;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TermekRepository extends JpaRepository<Termek, Long> {
    List<Termek> findByFajtaAndTipus(String fajta, String tipus);

    List<Termek> findByFajta(String fajta);

    List<Termek> findByTipus(String tipus);
}
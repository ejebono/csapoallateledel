package com.example.Szakdolgozat.repository;

import com.example.Szakdolgozat.model.Fiok;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface FiokRepository extends JpaRepository<Fiok, Long> {
    Optional<Fiok> findByEmail(String email);
}
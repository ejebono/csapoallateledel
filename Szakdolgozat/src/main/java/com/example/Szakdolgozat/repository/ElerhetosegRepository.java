package com.example.Szakdolgozat.repository;

import com.example.Szakdolgozat.model.Elerhetoseg;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ElerhetosegRepository extends JpaRepository<Elerhetoseg, Long> {
    List<Elerhetoseg> findByTeljesnevContainingIgnoreCase(String teljesnev);
}
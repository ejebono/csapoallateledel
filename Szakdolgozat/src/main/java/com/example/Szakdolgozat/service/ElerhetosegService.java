package com.example.Szakdolgozat.service;

import com.example.Szakdolgozat.model.Elerhetoseg;
import com.example.Szakdolgozat.repository.ElerhetosegRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElerhetosegService {

    private final ElerhetosegRepository elerhetosegRepository;

    public ElerhetosegService(ElerhetosegRepository elerhetosegRepository) {
        this.elerhetosegRepository = elerhetosegRepository;
    }
    public void uzenetMentese(String teljesnev, String eleremail, String targy, String uzenet) {
        Elerhetoseg elerhetoseg = new Elerhetoseg();
        elerhetoseg.setTeljesnev(teljesnev);
        elerhetoseg.setEleremail(eleremail);
        elerhetoseg.setTargy(targy);
        elerhetoseg.setUzenet(uzenet);

        elerhetosegRepository.save(elerhetoseg);
    }
    public List<Elerhetoseg> findAll() {
        return elerhetosegRepository.findAll();
    }
}
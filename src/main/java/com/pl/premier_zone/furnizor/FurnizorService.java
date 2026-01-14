package com.pl.premier_zone.furnizor;

import com.pl.premier_zone.proiecte.ProiecteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class FurnizorService {
    private final FurnizorRepository furnizorRepository;

    @Autowired
    public FurnizorService(FurnizorRepository furnizorRepository) {
        this.furnizorRepository = furnizorRepository;
    }

    public List<Furnizor> getFurnizori() {
        return furnizorRepository.findAll();
    }

    public Furnizor getFurnizorByName(String numef) {
        return furnizorRepository.findByNumef(numef)
                .orElse(null); // poți arunca excepție dacă vrei
    }

    public Furnizor saveFurnizor(Furnizor furnizor) {
        return furnizorRepository.save(furnizor);
    }
    public void deleteFurnizorById(Integer idf) {
        furnizorRepository.deleteById(idf);
    }
    public void deleteFurnizorByName(String numef) {
        furnizorRepository.deleteByNumef(numef);
    }
    //ret furnizorii dintr un anumit oras
    public List<Furnizor> getFurnizoriByOras(String oras) {
        return furnizorRepository.findAll().stream()   // preia toți furnizorii
                .filter(f -> f.getOras() != null && f.getOras().equalsIgnoreCase(oras))  // filtrare
                .collect(Collectors.toList());
    }
    public List<Furnizor> getFurnizoriByNumef(String numef) {
        return furnizorRepository.findAll().stream()
                .filter(f -> f.getNumef() != null && f.getNumef().equalsIgnoreCase(numef))
                .collect(Collectors.toList());
    }
    public List<Furnizor> getFurnizoriCuSA() {
        return furnizorRepository
                .findByNumefContainingOrderByOrasAscNumefDesc("S.A.");
    }
    @Autowired
    private ProiecteRepository proiecteRepository;



}
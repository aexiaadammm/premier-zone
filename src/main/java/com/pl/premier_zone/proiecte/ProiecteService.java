package com.pl.premier_zone.proiecte;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProiecteService {
    private final ProiecteRepository proiecteRepository;

    @Autowired
    public ProiecteService(ProiecteRepository proiecteRepository) {
        this.proiecteRepository = proiecteRepository;
    }

    public List<Proiecte> getAll() {
        return proiecteRepository.findAll();
    }

    public Proiecte save(Proiecte proiecte) {
        return proiecteRepository.save(proiecte);
    }

    public void deleteById(Integer idp) {
        proiecteRepository.deleteById(idp);
    }

        public List<Proiecte> getProiecte() {
            return proiecteRepository.findAll();


    }

    public void deleteByName(String numep) {
        proiecteRepository.deleteByNumep(numep);
    }

    public List<Proiecte> getByOras(String oras) {
        return proiecteRepository.findAll().stream()
                .filter(p -> p.getOras() != null && p.getOras().equalsIgnoreCase(oras))
                .collect(Collectors.toList());
    }

    public List<Proiecte> getByName(String numep) {
        return proiecteRepository.findAll().stream()
                .filter(p -> p.getNumep() != null && p.getNumep().equalsIgnoreCase(numep))
                .collect(Collectors.toList());
    }
    public Proiecte saveProiect(Proiecte proiecte) {
        return proiecteRepository.save(proiecte);
    }

    public void deleteProiectById(Integer idp) {
        proiecteRepository.deleteById(idp);
    }
    public List<Object[]> getCountsPerOras() {
        return proiecteRepository.getCountsPerOras();
    }
}

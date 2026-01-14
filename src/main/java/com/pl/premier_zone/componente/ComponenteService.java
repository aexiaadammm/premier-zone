package com.pl.premier_zone.componente;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ComponenteService {
    private final ComponenteRepository componenteRepository;

    @Autowired
    public ComponenteService(ComponenteRepository componenteRepository) {
        this.componenteRepository = componenteRepository;
    }

    public List<Componente> getAll() {
        return componenteRepository.findAll();
    }

    public Componente save(Componente componente) {
        return componenteRepository.save(componente);
    }

    public void deleteById(Integer idc) {
        componenteRepository.deleteById(idc);
    }

    public void deleteByName(String numec) {
        componenteRepository.deleteByNumec(numec);
    }

    public List<Componente> getByOras(String oras) {
        return componenteRepository.findAll().stream()
                .filter(c -> c.getOras() != null && c.getOras().equalsIgnoreCase(oras))
                .collect(Collectors.toList());
    }
    public List<Componente> getComponente() {
        return componenteRepository.findAll();
    }
    public List<Componente> getByName(String numec) {
        return componenteRepository.findAll().stream()
                .filter(c -> c.getNumec() != null && c.getNumec().equalsIgnoreCase(numec))
                .collect(Collectors.toList());
    }
    public Componente saveComponente(Componente componente) {
        return componenteRepository.save(componente);
    }

    public void deleteComponenteById(Integer idc) {
        componenteRepository.deleteById(idc);
    }
}

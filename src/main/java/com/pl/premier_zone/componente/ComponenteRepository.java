package com.pl.premier_zone.componente;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComponenteRepository extends JpaRepository<Componente, Integer> {
    void deleteByNumec(String numec);
    Optional<Componente> findByNumec(String numec);
}

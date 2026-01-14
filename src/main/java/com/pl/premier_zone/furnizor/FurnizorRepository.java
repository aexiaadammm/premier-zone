package com.pl.premier_zone.furnizor;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

//operatii de genu create delete nsert for the entity
@Repository
//acolo pun cheia primara care i de tip int
public interface FurnizorRepository extends JpaRepository<Furnizor, Integer> {
    void deleteByNumef(String numef);
    Optional<Furnizor> findByNumef(String numef);
    List<Furnizor> findByNumefContainingOrderByOrasAscNumefDesc(String keyword);
}

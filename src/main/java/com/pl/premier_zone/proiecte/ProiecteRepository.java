package com.pl.premier_zone.proiecte;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProiecteRepository extends JpaRepository<Proiecte, Integer> {
    void deleteByNumep(String numep);
    Optional<Proiecte> findByNumep(String numep);
    @Query("SELECT p.oras AS oras, COUNT(DISTINCT p) AS numarProiecte, " +
            "(SELECT COUNT(c) FROM Componente c WHERE c.oras = p.oras) AS numarComponente, " +
            "(SELECT COUNT(f) FROM Furnizor f WHERE f.oras = p.oras) AS numarFurnizori " +
            "FROM Proiecte p " +
            "GROUP BY p.oras")
    List<Object[]> getCountsPerOras();
    }



package com.pl.premier_zone.livrari;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LivrariRepository extends JpaRepository<Livrari, Integer> {


    @Query("SELECT l FROM Livrari l WHERE l.cantitate BETWEEN :min AND :max ORDER BY l.cantitate ASC")
    List<Livrari> findLivrariByCantitateRange(@Param("min") Integer min, @Param("max") Integer max);
    @Query("SELECT c.numec FROM Livrari l " +
            "JOIN Componente c ON l.idp = c.idc " +
            "JOIN Proiecte p ON l.idp = p.idp " +
            "WHERE p.oras = :oras " +
            "ORDER BY l.cantitate DESC")
    List<String> findTopComponentByCantitateInOras(@Param("oras") String oras);
    @Query("SELECT l.um, MIN(l.cantitate), AVG(l.cantitate), MAX(l.cantitate) " +
            "FROM Livrari l " +
            "WHERE l.idc = :idc " +
            "GROUP BY l.um")
    List<Object[]> getStatsByComponente(Integer idc);

    @Query(value = """
    SELECT f.numef, c.numec, p.oras
    FROM livrari l
    JOIN furnizori f ON l.idf = f.idf
    JOIN componente c ON l.idc = c.idc
    JOIN proiecte p ON l.idp = p.idp
    WHERE f.oras = p.oras
""", nativeQuery = true)
    List<Object[]> furnizorComponentaOras();


    @Query(value = """
    SELECT DISTINCT l1.idc AS idc1, l2.idc AS idc2
    FROM livrari l1
    JOIN livrari l2
      ON l1.idf = l2.idf
     AND l1.idp = l2.idp
     AND l1.idc < l2.idc
""", nativeQuery = true)
    List<Object[]> perechiComponente();

}

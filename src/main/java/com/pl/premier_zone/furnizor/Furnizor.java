package com.pl.premier_zone.furnizor;

import jakarta.persistence.*;

@Entity
@Table(name="furnizori")
public class Furnizor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idf;

    @Column(name = "numef", nullable = false, length = 50)
    private String numef;

    @Column(name = "stare")
    private Integer stare;

    @Column(name = "oras", length = 20)
    private String oras;

    // constructor fără parametri (OBLIGATORIU pentru JPA)
    public Furnizor() {}

    // getters și setters
    public Integer getIdf() {
        return idf;
    }

    public void setIdf(Integer idf) {
        this.idf = idf;
    }

    public String getNumef() {
        return numef;
    }

    public void setNumef(String numef) {
        this.numef = numef;
    }

    public Integer getStare() {
        return stare;
    }

    public void setStare(Integer stare) {
        this.stare = stare;
    }

    public String getOras() {
        return oras;
    }

    public void setOras(String oras) {
        this.oras = oras;
    }
}


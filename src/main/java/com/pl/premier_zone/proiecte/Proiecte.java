package com.pl.premier_zone.proiecte;

import jakarta.persistence.*;

@Entity
@Table(name="proiecte")
public class Proiecte {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idp;

    @Column(name = "numep", nullable = false, length = 50)
    private String numep;

    @Column(name = "oras", length = 50)
    private String oras;

    public Proiecte() {}

    // getters și setters
    public Integer getIdp() { return idp; }
    public void setIdp(Integer idp) { this.idp = idp; }

    public String getNumep() { return numep; }
    public void setNumep(String numep) { this.numep = numep; }

    public String getOras() { return oras; }
    public void setOras(String oras) { this.oras = oras; }
}

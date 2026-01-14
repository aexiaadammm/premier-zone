package com.pl.premier_zone.componente;

import jakarta.persistence.*;

@Entity
@Table(name="componente")
public class Componente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idc;

    @Column(name = "numec", nullable = false, length = 50)
    private String numec;

    @Column(name = "culoare", length = 50)
    private String culoare;

    @Column(name = "masa")
    private Integer masa;

    @Column(name = "oras", length = 50)
    private String oras;

    public Componente() {}

    // getters și setters
    public Integer getIdc() { return idc; }
    public void setIdc(Integer idc) { this.idc = idc; }

    public String getNumec() { return numec; }
    public void setNumec(String numec) { this.numec = numec; }

    public String getCuloare() { return culoare; }
    public void setCuloare(String culoare) { this.culoare = culoare; }

    public Integer getMasa() { return masa; }
    public void setMasa(Integer masa) { this.masa = masa; }

    public String getOras() { return oras; }
    public void setOras(String oras) { this.oras = oras; }
}

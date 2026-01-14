package com.pl.premier_zone.livrari;

import jakarta.persistence.*;

@Entity
@Table(name="livrari")
public class Livrari {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idf; // sau creezi id separat dacă vrei PK diferit

    @Column(name = "idc", nullable = false)
    private Integer idc;

    @Column(name = "idp", nullable = false)
    private Integer idp;

    @Column(name = "cantitate")
    private Integer cantitate;

    @Column(name = "um", length = 10)
    private String um;

    public Livrari() {}

    // getters și setters
    public Integer getIdf() { return idf; }
    public void setIdf(Integer idf) { this.idf = idf; }

    public Integer getIdc() { return idc; }
    public void setIdc(Integer idc) { this.idc = idc; }

    public Integer getIdp() { return idp; }
    public void setIdp(Integer idp) { this.idp = idp; }

    public Integer getCantitate() { return cantitate; }
    public void setCantitate(Integer cantitate) { this.cantitate = cantitate; }

    public String getUm() { return um; }
    public void setUm(String um) { this.um = um; }
}

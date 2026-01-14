package com.pl.premier_zone.controller;

import com.pl.premier_zone.furnizor.Furnizor;
import com.pl.premier_zone.furnizor.FurnizorService;
import com.pl.premier_zone.componente.Componente;
import com.pl.premier_zone.componente.ComponenteService;
import com.pl.premier_zone.proiecte.Proiecte;
import com.pl.premier_zone.proiecte.ProiecteService;
import com.pl.premier_zone.livrari.Livrari;
import com.pl.premier_zone.livrari.LivrariService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.repository.Query;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(path = "api/v1/all")
public class PremierZoneController {

    private final FurnizorService furnizorService;
    private final ComponenteService componenteService;
    private final ProiecteService proiecteService;
    private final LivrariService livrariService;

    @Autowired
    public PremierZoneController(
            FurnizorService furnizorService,
            ComponenteService componenteService,
            ProiecteService proiecteService,
            LivrariService livrariService
    ) {
        this.furnizorService = furnizorService;
        this.componenteService = componenteService;
        this.proiecteService = proiecteService;
        this.livrariService = livrariService;
    }

    //================ GET =================
    @GetMapping
    public Map<String, Object> getAllData() {
        Map<String, Object> response = new HashMap<>();
        response.put("furnizori", furnizorService.getFurnizori());
        response.put("componente", componenteService.getComponente());
        response.put("proiecte", proiecteService.getProiecte());
        response.put("livrari", livrariService.getLivrari());
        return response;
    }

    @GetMapping("/furnizori")
    public List<Furnizor> getFurnizori() {
        return furnizorService.getFurnizori();
    }

    @GetMapping("/componente")
    public List<Componente> getComponente() {
        return componenteService.getComponente();
    }

    @GetMapping("/proiecte")
    public List<Proiecte> getProiecte() {
        return proiecteService.getProiecte();
    }

    @GetMapping("/livrari")
    public List<Livrari> getLivrari() {
        return livrariService.getLivrari();
    }
    @GetMapping("/livrari/filter/cantitate")
    public List<Livrari> getLivrariByCantitate() {
        return livrariService.getLivrariByCantitateRange(100, 1000);
    }
    @GetMapping("/furnizori/filter/sa")
    public List<Furnizor> getFurnizoriSA() {
        return furnizorService.getFurnizoriCuSA();
    }

    @GetMapping("/livrari/top-component")
    public String getTopComponent(@RequestParam String oras) {
        return livrariService.getTopComponentInOras(oras);
    }


    @PostMapping("/furnizori")
    public Furnizor addFurnizor(@RequestBody Furnizor furnizor) {
        return furnizorService.saveFurnizor(furnizor);
    }

    @PostMapping("/componente")
    public Componente addComponente(@RequestBody Componente componente) {
        return componenteService.saveComponente(componente);
    }

    @PostMapping("/proiecte")
    public Proiecte addProiect(@RequestBody Proiecte proiecte) {
        return proiecteService.saveProiect(proiecte);
    }

    @PostMapping("/livrari")
    public Livrari addLivrare(@RequestBody Livrari livrari) {
        return livrariService.saveLivrare(livrari);
    }

    @PutMapping("/furnizori/{idf}")
    public Furnizor updateFurnizor(
            @PathVariable Integer idf,
            @RequestBody Furnizor furnizor
    ) {
        furnizor.setIdf(idf);
        return furnizorService.saveFurnizor(furnizor);
    }
    @PutMapping("/componente/{idc}")
    public Componente updateComponente(@PathVariable Integer idc, @RequestBody Componente componente) {
        componente.setIdc(idc);
        return componenteService.saveComponente(componente);
    }

    @PutMapping("/proiecte/{idp}")
    public Proiecte updateProiect(@PathVariable Integer idp, @RequestBody Proiecte proiecte) {
        proiecte.setIdp(idp);
        return proiecteService.saveProiect(proiecte);
    }

    @PutMapping("/livrari/{idf}")
    public Livrari updateLivrare(@PathVariable Integer idf, @RequestBody Livrari livrari) {
        livrari.setIdf(idf);
        return livrariService.saveLivrare(livrari);
    }

    @DeleteMapping("/furnizori/{idf}")
    public String deleteFurnizor(@PathVariable Integer idf) {
        furnizorService.deleteFurnizorById(idf);
        return "Furnizor cu ID " + idf + " a fost șters.";
    }
    @DeleteMapping("/componente/{idc}")
    public String deleteComponente(@PathVariable Integer idc) {
        componenteService.deleteComponenteById(idc);
        return "Componente cu ID " + idc + " a fost șters.";
    }

    @DeleteMapping("/proiecte/{idp}")
    public String deleteProiect(@PathVariable Integer idp) {
        proiecteService.deleteProiectById(idp);
        return "Proiect cu ID " + idp + " a fost șters.";
    }

    @DeleteMapping("/livrari/{idf}")
    public String deleteLivrare(@PathVariable Integer idf) {
        livrariService.deleteLivrareById(idf);
        return "Livrare cu ID " + idf + " a fost șters.";
    }


    @GetMapping("/stats/oras")
    public List<Object[]> getCountsPerOras() {
        return proiecteService.getCountsPerOras();
    }
    @GetMapping("/livrari/stats")
    public List<Object[]> getLivrariStats(@RequestParam Integer idc) {
        return livrariService.getStatsForComponente(idc);
    }
    @GetMapping("/join/a")
    public List<Object[]> joinA() {
        return livrariService.getFurnizorComponentaOras();
    }

    @GetMapping("/join/b")
    public List<Object[]> joinB() {
        return livrariService.getPerechiComponente();
    }


}

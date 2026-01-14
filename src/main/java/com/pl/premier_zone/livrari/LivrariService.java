package com.pl.premier_zone.livrari;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LivrariService {
    private final LivrariRepository livrariRepository;

    @Autowired
    public LivrariService(LivrariRepository livrariRepository) {
        this.livrariRepository = livrariRepository;
    }

    public List<Livrari> getAll() {
        return livrariRepository.findAll();
    }


    public List<Livrari> getLivrari() {
        return livrariRepository.findAll();
    }
    public List<Livrari> getLivrariByCantitateRange(int min, int max) {
        return livrariRepository.findLivrariByCantitateRange(min, max);
    }

    //    public Livrari save(Livrari livrari) {
//        return livrariRepository.save(livrari);
//    }
//
//    public void deleteById(Integer idf) {
//        livrariRepository.deleteById(idf);
//    }
    public Livrari saveLivrare(Livrari livrari) {
        return livrariRepository.save(livrari);
    }

    public void deleteLivrareById(Integer idf) {
        livrariRepository.deleteById(idf);
    }
    public String getTopComponentInOras(String oras) {
        List<String> result = livrariRepository.findTopComponentByCantitateInOras(oras);
        return result.isEmpty() ? "Nu există livrări pentru acest oraș" : result.get(0);
    }
    public List<Object[]> getStatsForComponente(Integer idc) {
        return livrariRepository.getStatsByComponente(idc);
    }
    // JOIN A
    public List<Object[]> getFurnizorComponentaOras() {
        return livrariRepository.furnizorComponentaOras();
    }

    // JOIN B
    public List<Object[]> getPerechiComponente() {
        return livrariRepository.perechiComponente();
    }
}

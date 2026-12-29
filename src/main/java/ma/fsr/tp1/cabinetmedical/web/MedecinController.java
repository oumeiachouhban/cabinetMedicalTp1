package ma.fsr.tp1.cabinetmedical.web;

import ma.fsr.tp1.cabinetmedical.model.Medecin;
import ma.fsr.tp1.cabinetmedical.service.MedecinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medecins")
public class MedecinController {

    @Autowired
    MedecinService medecinService;

    @GetMapping
    public List<Medecin> listeDesMedecins() {
        return medecinService.listeDesMedecins();
    }

    @PostMapping
    public Medecin enregistrerUnMedecin(@RequestBody Medecin medecin) {
        return medecinService.enregistrerUnMedecin(medecin);
    }

    @GetMapping("/{id}")
    public Medecin recupererUnMedecin(@PathVariable Long id) throws Exception {
        return medecinService.recupererUnMedecin(id);
    }

    @DeleteMapping("/{id}")
    public void supprimerUnMedecin(@PathVariable Long id) {
        medecinService.supprimerUnMedecin(id);
    }
}
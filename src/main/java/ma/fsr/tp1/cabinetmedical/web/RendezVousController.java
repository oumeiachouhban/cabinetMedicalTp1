package ma.fsr.tp1.cabinetmedical.web;

import ma.fsr.tp1.cabinetmedical.model.RendezVous;
import ma.fsr.tp1.cabinetmedical.service.RendezVousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rendezvous")
public class RendezVousController {

    @Autowired
    RendezVousService rendezVousService;

    @GetMapping
    public List<RendezVous> listeDesRendezvous() {
        return rendezVousService.listeDesRendezvous();
    }

    @GetMapping("/patient/{idPatient}")
    public List<RendezVous> listeDesRendezvousParPatient(@PathVariable Long idPatient) {
        return rendezVousService.listeDesRendezvousParPatient(idPatient);
    }

    @GetMapping("/medecin/{idMedecin}")
    public List<RendezVous> listeDesRendezvousParMedecin(@PathVariable Long idMedecin) {
        return rendezVousService.listeDesRendezvousParMedecin(idMedecin);
    }

    @PostMapping
    public RendezVous enregistrerUnRendezVous(@RequestBody RendezVous rendezVous) throws Exception {
        return rendezVousService.enregistrerUnRendezVous2(rendezVous);
    }

    @GetMapping("/{id}")
    public RendezVous recupererUnRendezVous(@PathVariable Long id) throws Exception {
        return rendezVousService.recupererUnRendezVous(id);
    }

    @DeleteMapping("/{id}")
    public void supprimerUnRendezVous(@PathVariable Long id) {
        rendezVousService.supprimerUnRendezVous(id);
    }
}
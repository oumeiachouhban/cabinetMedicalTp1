package ma.fsr.tp1.cabinetmedical.service;

import ma.fsr.tp1.cabinetmedical.model.Medecin;
import ma.fsr.tp1.cabinetmedical.repository.MedecinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedecinService {

    @Autowired
    MedecinRepository medecinRepository;

    // lister les médecins
    public List<Medecin> listeDesMedecins() {
        return medecinRepository.findAll();
    }

    // enregistrer un médecin
    public Medecin enregistrerUnMedecin(Medecin medecin) {
        return medecinRepository.save(medecin);
    }

    // récupérer un médecin
    public Medecin recupererUnMedecin(Long idMedecin) throws Exception {
        Optional<Medecin> medecin = medecinRepository.findById(idMedecin);
        if (medecin.isEmpty()) {
            throw new Exception("Le medecin n'existe pas");
        }
        return medecin.get();
    }

    // supprimer un médecin
    public void supprimerUnMedecin(Long idMedecin) {
        Optional<Medecin> medecin = medecinRepository.findById(idMedecin);
        if (medecin.isPresent()) {
            medecinRepository.delete(medecin.get());
        }
    }
}
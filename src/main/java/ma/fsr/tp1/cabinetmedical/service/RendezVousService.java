package ma.fsr.tp1.cabinetmedical.service;

import ma.fsr.tp1.cabinetmedical.model.Medecin;
import ma.fsr.tp1.cabinetmedical.model.Patient;
import ma.fsr.tp1.cabinetmedical.model.RendezVous;
import ma.fsr.tp1.cabinetmedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetmedical.repository.PatientRepository;
import ma.fsr.tp1.cabinetmedical.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RendezVousService {

    @Autowired
    RendezVousRepository rendezVousRepository;

    @Autowired
    MedecinRepository medecinRepository;

    @Autowired
    PatientRepository patientRepository;

    // lister les rendez-vous
    public List<RendezVous> listeDesRendezvous() {
        return rendezVousRepository.findAll();
    }

    // lister les rendez-vous d'un patient donné
    public List<RendezVous> listeDesRendezvousParPatient(Long idPatient) {
        return rendezVousRepository.findByPatientId(idPatient);
    }

    // lister les rendez-vous d'un medecin donné
    public List<RendezVous> listeDesRendezvousParMedecin(Long idMedecin) {
        return rendezVousRepository.findByMedecinId(idMedecin);
    }

    // enregistrer un rendez-vous (version 1 : retourne null si erreur)
    public RendezVous enregistrerUnRendezVous1(RendezVous rendezVous) {
        Optional<RendezVous> rendezVousDB = rendezVousRepository.findByDateRdv(rendezVous.getDateRdv());
        if (rendezVousDB.isEmpty()) {
            Optional<Medecin> medecin = medecinRepository.findById(rendezVous.getMedecin().getId());
            if (medecin.isPresent()) {
                Optional<Patient> patient = patientRepository.findById(rendezVous.getPatient().getId());
                if (patient.isPresent()) {
                    return rendezVousRepository.save(rendezVous);
                }
            }
        }
        return null;
    }

    // enregistrer un rendez-vous (version 2 : lève une exception si erreur)
    public RendezVous enregistrerUnRendezVous2(RendezVous rendezVous) throws Exception {
        if (rendezVous.getDateRdv() == null) {
            throw new Exception("La date du RDV est obligatoire");
        }
        Optional<RendezVous> rendezVousDB = rendezVousRepository.findByDateRdv(rendezVous.getDateRdv());
        if (rendezVousDB.isPresent()) {
            throw new Exception("Le RDV est pris par un patient");
        }
        if (rendezVous.getMedecin() == null || rendezVous.getMedecin().getId() == null) {
            throw new Exception("Le medecin n'existe pas");
        }
        Optional<Medecin> medecin = medecinRepository.findById(rendezVous.getMedecin().getId());
        if (medecin.isEmpty()) {
            throw new Exception("Le medecin n'existe pas");
        }
        if (rendezVous.getPatient() == null || rendezVous.getPatient().getId() == null) {
            throw new Exception("Le patient n'existe pas");
        }
        Optional<Patient> patient = patientRepository.findById(rendezVous.getPatient().getId());
        if (patient.isEmpty()) {
            throw new Exception("Le patient n'existe pas");
        }

        return rendezVousRepository.save(rendezVous);
    }

    // récupérer un rendez-vous
    public RendezVous recupererUnRendezVous(Long idRendezVous) throws Exception {
        Optional<RendezVous> rendezVous = rendezVousRepository.findById(idRendezVous);
        if (rendezVous.isEmpty()) {
            throw new Exception("Le rendez-vous n'existe pas");
        }
        return rendezVous.get();
    }

    // supprimer un rendez-vous
    public void supprimerUnRendezVous(Long idRendezVous) {
        Optional<RendezVous> rendezVous = rendezVousRepository.findById(idRendezVous);
        if (rendezVous.isPresent()) {
            rendezVousRepository.delete(rendezVous.get());
        }
    }
}
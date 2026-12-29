package ma.fsr.tp1.cabinetmedical.service;

import ma.fsr.tp1.cabinetmedical.model.Consultation;
import ma.fsr.tp1.cabinetmedical.model.RendezVous;
import ma.fsr.tp1.cabinetmedical.repository.ConsultationRepository;
import ma.fsr.tp1.cabinetmedical.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ConsultationService {

    @Autowired
    ConsultationRepository consultationRepository;

    @Autowired
    RendezVousRepository rendezVousRepository;

    // lister les consultations
    public List<Consultation> listeDesConsultations() {
        return consultationRepository.findAll();
    }

    // enregistrer une consultation à partir d'un rendez-vous
    public Consultation enregistrerUneConsultation(Consultation consultation) throws Exception {
        if (consultation.getDateConsultation() == null) {
            throw new Exception("La date de consultation est obligatoire");
        }
        if (consultation.getRapport() == null || consultation.getRapport().isBlank()) {
            throw new Exception("Le rapport est obligatoire");
        }
        if (consultation.getRendezVous() == null || consultation.getRendezVous().getId() == null) {
            throw new Exception("Le rendez-vous est obligatoire");
        }

        Optional<RendezVous> rdv = rendezVousRepository.findById(consultation.getRendezVous().getId());
        if (rdv.isEmpty()) {
            throw new Exception("Le rendez-vous n'existe pas");
        }

        consultation.setRendezVous(rdv.get());
        return consultationRepository.save(consultation);
    }
}
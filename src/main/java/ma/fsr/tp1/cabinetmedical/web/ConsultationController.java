package ma.fsr.tp1.cabinetmedical.web;

import ma.fsr.tp1.cabinetmedical.model.Consultation;
import ma.fsr.tp1.cabinetmedical.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/consultations")
public class ConsultationController {

    @Autowired
    ConsultationService consultationService;

    @GetMapping
    public List<Consultation> listeDesConsultations() {
        return consultationService.listeDesConsultations();
    }

    @PostMapping
    public Consultation enregistrerUneConsultation(@RequestBody Consultation consultation) throws Exception {
        return consultationService.enregistrerUneConsultation(consultation);
    }
}
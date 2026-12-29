package ma.fsr.tp1.cabinetmedical.config;

import ma.fsr.tp1.cabinetmedical.model.Medecin;
import ma.fsr.tp1.cabinetmedical.model.Patient;
import ma.fsr.tp1.cabinetmedical.repository.MedecinRepository;
import ma.fsr.tp1.cabinetmedical.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    PatientRepository patientRepository;

    @Autowired
    MedecinRepository medecinRepository;

    @Override
    public void run(String... args) {
        patientRepository.save(new Patient(null, "Ahmed Alami",
                LocalDate.of(1990, 5, 12), "M", "0600000001"));
        patientRepository.save(new Patient(null, "Salma Bennani",
                LocalDate.of(1985, 11, 3), "F", "0600000002"));

        medecinRepository.save(new Medecin(null, "Dr. Karim Idrissi",
                "Cardiologie", "karim@cabinet.ma"));
        medecinRepository.save(new Medecin(null, "Dr. Leila Amrani",
                "Généraliste", "leila@cabinet.ma"));
    }
}
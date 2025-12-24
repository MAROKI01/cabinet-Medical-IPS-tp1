package ma.fsr.com.cabinetmedtp1.service;


import lombok.AllArgsConstructor;
import ma.fsr.com.cabinetmedtp1.model.Patient;
import ma.fsr.com.cabinetmedtp1.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class PatientService {
    @Autowired
    PatientRepository patientRepository;

    public Patient create(Patient patient) throws Exception {
        if (patient.getTelephone() == null)
        {
            throw new Exception("Telephone est obligatoire");
        }
        return patientRepository.save(patient);
    }

    public List<Patient> list()
    {
        return patientRepository.findAll();
    }

    public void delete(Long idPatient)
    {
        Patient patient = patientRepository.findById(idPatient).orElse(null);
        if (patient != null)
            patientRepository.delete(patient);
    }
}

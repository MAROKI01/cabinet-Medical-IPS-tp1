package ma.fsr.com.cabinetmedtp1.web;


import ma.fsr.com.cabinetmedtp1.model.Patient;
import ma.fsr.com.cabinetmedtp1.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientRestController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public Patient createPatient(@RequestBody Patient patient) throws Exception {
        return patientService.create(patient);
    }

    @GetMapping
    public List<Patient> listPatient()
    {
        return patientService.list();
    }
}

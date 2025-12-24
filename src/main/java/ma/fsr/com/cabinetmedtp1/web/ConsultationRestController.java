package ma.fsr.com.cabinetmedtp1.web;

import jakarta.persistence.Entity;
import ma.fsr.com.cabinetmedtp1.model.Consultation;
import ma.fsr.com.cabinetmedtp1.model.Medecin;
import ma.fsr.com.cabinetmedtp1.service.ConsultationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/consultation")
public class ConsultationRestController {
    @Autowired
    private ConsultationService consultationService;

    @PostMapping
    public Consultation createPatient(@RequestBody Consultation consultation) throws Exception {
        return consultationService.create(consultation);
    }

    @GetMapping
    public List<Consultation> listPatient()
    {
        return consultationService.list();
    }
}

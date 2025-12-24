package ma.fsr.com.cabinetmedtp1.web;

import ma.fsr.com.cabinetmedtp1.model.Patient;
import ma.fsr.com.cabinetmedtp1.model.RendezVous;
import ma.fsr.com.cabinetmedtp1.service.RendezVousService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.SpringVersion;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/rendezvous")
public class RendezVousRestController {

    @Autowired
    private RendezVousService rendezVousService;

    @PostMapping
    public RendezVous createPatient(@RequestBody RendezVous rendezVous) throws Exception {
        return rendezVousService.create(rendezVous);
    }

    @GetMapping
    public List<RendezVous> listPatient()
    {
        return rendezVousService.list();
    }
}

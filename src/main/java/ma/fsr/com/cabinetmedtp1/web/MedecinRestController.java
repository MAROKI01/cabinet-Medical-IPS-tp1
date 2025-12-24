package ma.fsr.com.cabinetmedtp1.web;

import ma.fsr.com.cabinetmedtp1.model.Medecin;
import ma.fsr.com.cabinetmedtp1.service.MedecinService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/medecins")
@RestController
public class MedecinRestController {

    @Autowired
    private MedecinService medecinService;

    @PostMapping
    public Medecin createPatient(@RequestBody Medecin medecin) throws Exception {
        return medecinService.create(medecin);
    }

    @GetMapping
    public List<Medecin> listPatient()
    {
        return medecinService.list();
    }
}

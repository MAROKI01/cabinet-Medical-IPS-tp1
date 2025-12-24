package ma.fsr.com.cabinetmedtp1.service;

import lombok.AllArgsConstructor;
import ma.fsr.com.cabinetmedtp1.model.Medecin;
import ma.fsr.com.cabinetmedtp1.repository.MedecinRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MedecinService {
    @Autowired
    MedecinRepository medecinRepository;

    public Medecin create(Medecin medecin) throws Exception {
        if (medecin.getEmail() == null)
        {
            throw new Exception("Email est obligatoire");
        }
        return medecinRepository.save(medecin);
    }

    public List<Medecin> list()
    {
        return medecinRepository.findAll();
    }

    public void delete(Long idPatient)
    {
        Medecin medecin = medecinRepository.findById(idPatient).orElse(null);
        if (medecin != null)
            medecinRepository.delete(medecin);
    }
}
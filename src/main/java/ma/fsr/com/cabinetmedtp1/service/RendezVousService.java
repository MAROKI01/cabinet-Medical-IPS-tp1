package ma.fsr.com.cabinetmedtp1.service;


import lombok.AllArgsConstructor;
import ma.fsr.com.cabinetmedtp1.model.RendezVous;
import ma.fsr.com.cabinetmedtp1.repository.RendezVousRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RendezVousService {
    @Autowired
    RendezVousRepository rendezVousRepository;

    public RendezVous create(RendezVous rendezVous) throws Exception {
        if (rendezVous.getStatut() == null)
        {
            throw new Exception("Statue est obligatoire");
        }
        return rendezVousRepository.save(rendezVous);
    }

    public List<RendezVous> list()
    {
        return rendezVousRepository.findAll();
    }

    public void delete(Long idPatient)
    {
        RendezVous rendezVous = rendezVousRepository.findById(idPatient).orElse(null);
        if (rendezVous != null)
            rendezVousRepository.delete(rendezVous);
    }
}

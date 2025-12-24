package ma.fsr.com.cabinetmedtp1.service;

import lombok.AllArgsConstructor;
import ma.fsr.com.cabinetmedtp1.model.Consultation;
import ma.fsr.com.cabinetmedtp1.repository.ConsultaionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ConsultationService {
    @Autowired
    ConsultaionRepository consultaionRepository;

    public Consultation create(Consultation consultation) throws Exception {
        if (consultation.getRapport() == null)
        {
            throw new Exception("Rapport est obligatoire");
        }
        return consultaionRepository.save(consultation);
    }

    public List<Consultation> list()
    {
        return consultaionRepository.findAll();
    }

    public void delete(Long idPatient)
    {
        Consultation consultation = consultaionRepository.findById(idPatient).orElse(null);
        if (consultation != null)
            consultaionRepository.delete(consultation);
    }
}

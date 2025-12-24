package ma.fsr.com.cabinetmedtp1.repository;

import ma.fsr.com.cabinetmedtp1.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, Long> {

}

package com.MedicoApp.AppMed.Patient.Repository;


import com.MedicoApp.AppMed.Doctor.Model.Doctor;
import com.MedicoApp.AppMed.Patient.Model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;


public interface PatientRepository extends JpaRepository<Patient, Long>{



    @Query("""
            select p.ativo
            from Patient p
            where
            p.id = :id

""")
    Boolean findActiveById(Long id);

    List<Patient> findPatientByAtivoTrue();

    List<Patient> findPatientByAtivoFalse();
}

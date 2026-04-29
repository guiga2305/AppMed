package com.MedicoApp.AppMed.Doctor.Repository;

import com.MedicoApp.AppMed.Doctor.Especialidade;
import com.MedicoApp.AppMed.Doctor.Model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;


import java.time.LocalDateTime;
import java.util.List;


public interface DoctorRepository extends JpaRepository<Doctor, Long  >{

    @Query("""
           select d from Doctor d
           where
           d.ativo = true
           and 
           d.especialidade = :especialidade
           and
              d.id not in(
                   select c.doctor.id from Consultation c
                   where
                   c.date = :date
           )
           order by rand()
           limit 1
           
                                                                  
                      """)
    List<Doctor> DoctorAleatorio(Especialidade especialidade, LocalDateTime date);

    @Query("""
            select d.ativo
            from Doctor d
            where
            d.id = :id

""")
    Boolean findAtivoById(Long id);

    List<Doctor> findDoctorByAtivoTrue();

    List<Doctor> findDoctorByAtivoFalse();

}



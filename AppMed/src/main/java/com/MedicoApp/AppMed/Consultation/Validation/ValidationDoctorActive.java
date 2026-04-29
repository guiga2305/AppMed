package com.MedicoApp.AppMed.Consultation.Validation;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Doctor.Repository.DoctorRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationDoctorActive implements ValidationConsultation {

    @Autowired
    private DoctorRepository repository;

    public  void validar(RequestConsultation dados){

        if(dados == null || dados.getIdDoctor()==null){
            return;
        }

        Long doctorId = dados.getIdDoctor();

        if (!repository.existsById(doctorId)) {
            throw new ValidadionException("Médico não encontrado para id: " + doctorId);
        }

        Boolean doctorIsActive = repository.findAtivoById(doctorId);

        if (!Boolean.TRUE.equals(doctorIsActive)) {
            throw new ValidadionException("Consulta não pode ser agendada com médico inativo");
        }

    }
}

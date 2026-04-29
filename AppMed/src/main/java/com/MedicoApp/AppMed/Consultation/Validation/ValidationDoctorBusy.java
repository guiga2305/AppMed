package com.MedicoApp.AppMed.Consultation.Validation;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Consultation.Repository.ConsultationRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationDoctorBusy implements ValidationConsultation{

    @Autowired
    private ConsultationRepository repository;

    public void validar(RequestConsultation dados){
        var doctorHasConsultationSameTime = repository.existsByDoctorIdAndDate(dados.getIdDoctor(), dados.getDate());
        if (doctorHasConsultationSameTime){
            throw new ValidadionException("Médico já possui outra consulta agendada nesse mesmo horário");
        }

    }
}

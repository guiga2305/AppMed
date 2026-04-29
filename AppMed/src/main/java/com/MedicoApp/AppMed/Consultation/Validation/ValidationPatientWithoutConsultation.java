package com.MedicoApp.AppMed.Consultation.Validation;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Consultation.Repository.ConsultationRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationPatientWithoutConsultation implements ValidationConsultation{

    @Autowired
    private ConsultationRepository repository;

    public void validar(RequestConsultation dados) {

        var firstTime = dados.getDate().withHour(7);
        var lastTime = dados.getDate().withHour(18);
        var patientHasConsultationThatDay = repository.existsByPatientIdAndDateBetween(dados.getIdPatient(), firstTime,  lastTime);
        if(patientHasConsultationThatDay){
            throw new ValidadionException("Paciente já possui uma consulta agendada nesse dia");
        }
    }
}

package com.MedicoApp.AppMed.Consultation.Validation;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDateTime;

@Service
public class ValidationAdvanceTime implements ValidationConsultation {

    public void validar(RequestConsultation dados){

        var dateConsultation = dados.getDate();

        var now = LocalDateTime.now();

        var difference = Duration.between(now, dateConsultation). toMinutes();

        if( difference < 30 ){

            throw new ValidadionException("consulta deve ser agendada com antecedência de no mínimo 30 minutos");
        }
    }
}

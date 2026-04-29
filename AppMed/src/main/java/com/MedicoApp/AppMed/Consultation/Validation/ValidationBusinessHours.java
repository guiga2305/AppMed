package com.MedicoApp.AppMed.Consultation.Validation;


import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.stereotype.Service;

import java.time.DayOfWeek;

@Service
public class ValidationBusinessHours implements ValidationConsultation{

    public void validar(RequestConsultation dados){
        var dateConsultation = dados.getDate();

        var sunday = dateConsultation.getDayOfWeek().equals(DayOfWeek.SUNDAY);
        var beforeOpening = dateConsultation.getHour() < 7;
        var afterShutdown = dateConsultation.getHour() > 18;

        if(sunday || beforeOpening || afterShutdown){
            throw new ValidadionException("consulta fora do horário da funciomaneto");

        }
    }

}

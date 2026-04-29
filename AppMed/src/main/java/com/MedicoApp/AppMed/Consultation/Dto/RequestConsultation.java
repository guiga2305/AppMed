package com.MedicoApp.AppMed.Consultation.Dto;


import com.MedicoApp.AppMed.Consultation.Model.Consultation;
import com.MedicoApp.AppMed.Doctor.Especialidade;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.antlr.v4.runtime.misc.NotNull;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestConsultation {

    private Long idDoctor;

    @NotNull
    private Long idPatient;

    @NotNull
    private LocalDateTime date;

    Especialidade especialidade;


}

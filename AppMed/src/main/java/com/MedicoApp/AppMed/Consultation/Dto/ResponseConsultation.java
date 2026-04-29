package com.MedicoApp.AppMed.Consultation.Dto;

import com.MedicoApp.AppMed.Consultation.Model.Consultation;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ResponseConsultation {

    private Long idConsultation;

    private Long idDoctor;

    private Long idPatient;

    private LocalDateTime date;

    public ResponseConsultation(Consultation consultation) {
        this(consultation.getId(), consultation.getDoctor().getId(), consultation.getPatient().getId(), consultation.getDate() );
    }
}

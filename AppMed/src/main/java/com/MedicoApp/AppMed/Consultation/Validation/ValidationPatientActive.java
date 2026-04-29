package com.MedicoApp.AppMed.Consultation.Validation;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Patient.Repository.PatientRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ValidationPatientActive implements ValidationConsultation{

    @Autowired
    private PatientRepository repository;

    public void validar(RequestConsultation dados){
        var patientIsActive = repository.findActiveById(dados.getIdPatient());
        if(!patientIsActive){
            throw new ValidadionException("Consulta não pode ser agendada com paciente inativo ") ;
        }
    }
}

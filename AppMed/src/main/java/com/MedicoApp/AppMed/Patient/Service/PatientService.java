package com.MedicoApp.AppMed.Patient.Service;

import com.MedicoApp.AppMed.Doctor.Dto.ResponseDoctor;
import com.MedicoApp.AppMed.Patient.DTO.RequestPacient;
import com.MedicoApp.AppMed.Patient.DTO.ResponsePacient;

import java.util.List;

public interface PatientService {


    void createPatient(RequestPacient requestPatient);

    List<ResponsePacient> listPatient();

    List<ResponsePacient> listPatientInativo();

    List<ResponsePacient> listPatientAtivo();

    ResponsePacient getPatient(Long id);

    void updatePatient(RequestPacient requestPacient);

    void deletePatient(Long id );


}

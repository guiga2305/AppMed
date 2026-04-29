package com.MedicoApp.AppMed.Consultation.Service;

import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Consultation.Dto.ResponseConsultation;
import com.MedicoApp.AppMed.Consultation.Model.Consultation;
import com.MedicoApp.AppMed.Consultation.Repository.ConsultationRepository;
import com.MedicoApp.AppMed.Consultation.Validation.ValidationConsultation;
import com.MedicoApp.AppMed.Doctor.Model.Doctor;
import com.MedicoApp.AppMed.Doctor.Repository.DoctorRepository;
import com.MedicoApp.AppMed.Patient.Repository.PatientRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ConsultationServiceImpl {

    @Autowired
    private ConsultationRepository consultationRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private List<ValidationConsultation> validadores;

    public ResponseConsultation agendar(RequestConsultation dados) {

        if (dados == null) {
            throw new ValidadionException("Dados da consulta não informados");
        }

        if (dados.getIdPatient() == null) {
            throw new ValidadionException("ID do paciente é obrigatório");
        }

        if (!patientRepository.existsById(dados.getIdPatient())) {
            throw new ValidadionException("ID do paciente não existe");
        }

        if (dados.getIdPatient() != null && !doctorRepository.existsById(dados.getIdDoctor())) {
            throw new ValidadionException("ID do médico não existe");
        }

        validadores.forEach(v -> v.validar(dados));

        var patient = patientRepository.getReferenceById(dados.getIdPatient());
        var doctor = escolherMedico(dados);
        if(doctor == null){
            throw new ValidadionException("Não exite medico disponivel na data");
        }

        var consulta = new Consultation(null, doctor,patient, dados.getDate());
        consultationRepository.save(consulta);

         return new ResponseConsultation(consulta);
    }

    private Doctor escolherMedico(RequestConsultation dados) {
        if(dados.getIdPatient() != null){
            return doctorRepository.findById(dados.getIdDoctor()).orElseThrow(() -> new ValidadionException("Medico com id" + dados.getIdDoctor() + " não encontrado" )) ;
        }

        if (dados.getEspecialidade() == null){
            throw new ValidadionException("Especialidade é obrigatória");
        }


        var medicos = doctorRepository.DoctorAleatorio(dados.getEspecialidade(), dados.getDate());
        return medicos.isEmpty() ? null : medicos.get(0);
    }
}

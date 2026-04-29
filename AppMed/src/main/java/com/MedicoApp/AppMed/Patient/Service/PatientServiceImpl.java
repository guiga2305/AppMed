package com.MedicoApp.AppMed.Patient.Service;


import com.MedicoApp.AppMed.Patient.DTO.RequestPacient;
import com.MedicoApp.AppMed.Patient.DTO.ResponsePacient;
import com.MedicoApp.AppMed.Patient.Model.Patient;
import com.MedicoApp.AppMed.Patient.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientServiceImpl implements PatientService {

    @Autowired
    PatientRepository repository;


    @Override
    public void createPatient(RequestPacient requestPacient){
        try{
            Patient patient = new Patient(requestPacient);

            repository.save(patient);
        } catch (Exception e) {
            throw new RuntimeException("Erro ao criar o paciente");
        }
    }


    @Override
    public List<ResponsePacient> listPatient(){
        List<Patient> patients = repository.findAll();

        return patients.stream().map(patient -> {
            ResponsePacient dto = new ResponsePacient();

            dto.setId(patient.getId());
            dto.setName(patient.getNome());
            dto.setCpf(patient.getCpf());
            dto.setEmail(patient.getEmail());
            dto.setPhone(patient.getPhone());
            return dto;
            }).toList();
    }

    public List<ResponsePacient> listPatientAtivo(){
        List<Patient> patients = repository.findPatientByAtivoTrue();

        return patients.stream().map(patient ->  {
            ResponsePacient dto = new ResponsePacient();

            dto.setId(patient.getId());
            dto.setName(patient.getNome());
            dto.setCpf(patient.getCpf());
            dto.setEmail(patient.getEmail());
            dto.setPhone(patient.getPhone());
            return dto;
        }).toList();
    }

    public List<ResponsePacient> listPatientInativo(){
        List<Patient> patients = repository.findPatientByAtivoFalse();

        return patients.stream().map(patient ->  {
            ResponsePacient dto = new ResponsePacient();

            dto.setId(patient.getId());
            dto.setName(patient.getNome());
            dto.setCpf(patient.getCpf());
            dto.setEmail(patient.getEmail());
            dto.setPhone(patient.getPhone());
            return dto;
        }).toList();

    }


    @Override
    public ResponsePacient getPatient(Long id){
        Patient patient = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Paciente nao encontrado" + id));

        ResponsePacient dto = new ResponsePacient();
        dto.setId(patient.getId());
        dto.setName(patient.getNome());
        dto.setCpf(patient.getCpf());
        dto.setEmail(patient.getEmail());
        dto.setPhone(patient.getPhone());

        return dto;
    }

    @Override
    public void updatePatient(RequestPacient request){

        Optional<Patient> optionalPatient = repository.findById(request.getId());

        if (optionalPatient.isEmpty()){
            throw new RuntimeException("ID não encontrado");
        }

        Patient patient = new Patient();
        patient.setNome(request.getName());
        patient.setEmail(request.getEmail());
        patient.setPhone(request.getPhone());

        repository.save(patient);
    }

    @Override
    public void deletePatient(Long id){
        if (repository.existsById(id)){
            repository.deleteById(id);
        }else {
            throw new RuntimeException("Paciente não encontrado pelo id " + id);
        }

    }
}

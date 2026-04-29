package com.MedicoApp.AppMed.Doctor.Service;

import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctor;
import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctorUpdate;
import com.MedicoApp.AppMed.Doctor.Dto.ResponseDoctor;
import com.MedicoApp.AppMed.Doctor.Model.Doctor;
import com.MedicoApp.AppMed.Doctor.Repository.DoctorRepository;
import com.MedicoApp.AppMed.Infra.Exception.ValidadionException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service("UserServiceImpl")
public class DoctorServiceImpl implements DoctorService {

    @Autowired
    private DoctorRepository repository;

    @Override
    public void createDoctor(RequestDoctor requestDoctor){
        try{
            Doctor doctor = new Doctor(requestDoctor);
            repository.save(doctor);

        } catch (RuntimeException e) {
            throw new RuntimeException("Erro ao criar úsuario", e);
        }
    }

    @Override
    public List<ResponseDoctor> listDoctor(){
        List<Doctor> doctors =repository.findAll();

        return doctors.stream().map(doctor ->{
            ResponseDoctor dto = new ResponseDoctor();

            dto.setId(doctor.getId());
            dto.setName(doctor.getName());
            dto.setCpf(doctor.getCpf());
            dto.setPhone(doctor.getPhone());
            dto.setEspecialidade(doctor.getEspecialidade());
            dto.setCrm(doctor.getCrm());
            return dto;
        }).toList();
    }

    @Override
    public List<ResponseDoctor> listDoctorAtivo(){
        List<Doctor> doctors =repository.findDoctorByAtivoTrue();

        return doctors.stream().map(doctor -> {
            ResponseDoctor dto = new ResponseDoctor();

            dto.setId(doctor.getId());
            dto.setName(doctor.getName());
            dto.setCpf(doctor.getCpf());
            dto.setPhone(doctor.getPhone());
            dto.setEspecialidade(doctor.getEspecialidade());
            dto.setCrm(doctor.getCrm());
            return dto;
        }).toList();
    }

    @Override
    public List<ResponseDoctor> listDoctorInativo(){
        List<Doctor> doctors = repository.findDoctorByAtivoFalse();

        return doctors.stream().map(doctor -> {
            ResponseDoctor dto = new ResponseDoctor();

            dto.setId(doctor.getId());
            dto.setName(doctor.getName());
            dto.setCpf(doctor.getCpf());
            dto.setPhone(doctor.getPhone());
            dto.setEspecialidade(doctor.getEspecialidade());
            dto.setCrm(doctor.getCrm());
            return dto;
        }).toList();

    }


    @Override
    public ResponseDoctor getDoctor(Long id){

        Doctor doctor = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado: " + id));

        ResponseDoctor responseDoctor = new ResponseDoctor();
        responseDoctor.setId(doctor.getId());
        responseDoctor.setName(doctor.getName());
        responseDoctor.setCpf(doctor.getCpf());
        responseDoctor.setPhone(doctor.getPhone());
        responseDoctor.setEspecialidade(doctor.getEspecialidade());
        responseDoctor.setCrm(doctor.getCrm());

        return responseDoctor;

    }

    public ResponseDoctor getDoctorCrm(String crm){

        ResponseDoctor responseDoctor = new ResponseDoctor();

        responseDoctor.setCrm(responseDoctor.getCrm());

        return responseDoctor;

    }

    @Override
    public void updateDoctor(RequestDoctorUpdate requestUpdate){

        Optional<Doctor> doctorOptional = repository.findById(requestUpdate.getId());

        if (doctorOptional.isEmpty()){
            throw new RuntimeException("Id não encontradp");
        }

        Doctor doctor = doctorOptional.get();
        doctor.setName(requestUpdate.getName());
        doctor.setPhone(requestUpdate.getPhone());
        doctor.setEspecialidade(requestUpdate.getEspecialidade());

        repository.save(doctor);
    }

    @Override
    public void deleteDoctor(Long id ){
        var optional = repository.findById(id);
        if (optional.isEmpty()){
            throw new ValidadionException("Usuário não encontrado: " + id);
        }

        Doctor doctor = optional.get();
        doctor.setAtivo(false);
        repository.save(doctor);
    }
}

package com.MedicoApp.AppMed.Doctor.Service;

import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctor;
import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctorUpdate;
import com.MedicoApp.AppMed.Doctor.Dto.ResponseDoctor;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DoctorService {

    void createDoctor(RequestDoctor requestUser);

    List<ResponseDoctor> listDoctor();

    List<ResponseDoctor> listDoctorAtivo();

    List<ResponseDoctor> listDoctorInativo();

    ResponseDoctor getDoctor(Long id);

    void updateDoctor(RequestDoctorUpdate requestUserUpdate);

    void deleteDoctor(Long id);

    ResponseDoctor getDoctorCrm(String crm);
}

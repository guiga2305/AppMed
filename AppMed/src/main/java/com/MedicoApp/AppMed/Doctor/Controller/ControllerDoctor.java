package com.MedicoApp.AppMed.Doctor.Controller;

import com.MedicoApp.AppMed.Doctor.Repository.DoctorRepository;
import com.MedicoApp.AppMed.Doctor.Service.DoctorServiceImpl;
import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctor;
import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctorUpdate;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("med/users")
@SecurityRequirement(name = "bearer-key")
public class ControllerDoctor {
    

    @Autowired
    private DoctorServiceImpl doctorImpl;

    @Autowired
    private DoctorRepository doctorRepository;

    @PostMapping
    public ResponseEntity<?> createDoctor(@RequestBody RequestDoctor requestDoctor){

        try{
            doctorImpl.createDoctor(requestDoctor);
        return ResponseEntity.status(HttpStatus.CREATED).body("Doctor created");
        }
        catch(Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> listDoctors(){
        try{
            return ResponseEntity.ok(doctorImpl.listDoctor());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/all/active")
    public ResponseEntity<?> listActiveDoctors(){
        try{
            return ResponseEntity.ok(doctorImpl.listDoctorAtivo());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/all/inative")
    public ResponseEntity<?> listInactiveDoctors(){
        try{
            return ResponseEntity.ok(doctorImpl.listDoctorInativo());
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }


    @GetMapping("/id/{id}")
    public ResponseEntity<?> getDoctor(@PathVariable Long id){
        try{
            return ResponseEntity.ok(doctorImpl.getDoctor(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/crm/{crm}")
    public ResponseEntity<?> getDoctorCrm(@PathVariable String crm){
        try{
            return ResponseEntity.ok(doctorImpl.getDoctorCrm(crm));
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updateDoctor(@RequestBody RequestDoctorUpdate requestDoctor){
        try{
            doctorImpl.updateDoctor(requestDoctor);
            return ResponseEntity.status(HttpStatus.CREATED).body("Doctor updated");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDoctor(@PathVariable Long id){
        try{
            doctorImpl.deleteDoctor(id);
            return ResponseEntity.ok("Doctor deleted");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}

package com.MedicoApp.AppMed.Patient.Controller;

import com.MedicoApp.AppMed.Patient.DTO.RequestPacient;
import com.MedicoApp.AppMed.Patient.Service.PatientServiceImpl;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("med/paciente")
@SecurityRequirement(name = "bearer-key")
public class ControllerPacient {

    @Autowired
    PatientServiceImpl patientService;

    @PostMapping
    public ResponseEntity<?>createPatient(@RequestBody RequestPacient request){

        try{
            patientService.createPatient(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Paciente created");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> listPatient(){
        try{
            return ResponseEntity.ok(patientService.listPatient());

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("all/active")
    public ResponseEntity<?> listActivePatient(){
        try{
            return ResponseEntity.ok(patientService.listPatientAtivo());
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @GetMapping("/all/inative")
    public ResponseEntity<?> listInativePatient(){
        try{
            return ResponseEntity.ok(patientService.listPatientInativo());
    }catch (Exception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());}
    }

    @GetMapping("/id/{id}")
    public ResponseEntity<?> getPatientById(@PathVariable Long id){
        try{
            return ResponseEntity.ok(patientService.getPatient(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @PutMapping("/update")
    public ResponseEntity<?> updatePatient(@RequestBody RequestPacient request){
        try{
            patientService.updatePatient(request);
            return ResponseEntity.status(HttpStatus.CREATED).body("Paciente updated");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deletePatient(@PathVariable Long id){
        try{
            patientService.deletePatient(id);
            return ResponseEntity.ok("Paciente deleted");
        }catch (Exception e){
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }

}

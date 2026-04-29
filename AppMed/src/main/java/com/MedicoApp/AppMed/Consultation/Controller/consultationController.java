package com.MedicoApp.AppMed.Consultation.Controller;


import com.MedicoApp.AppMed.Consultation.Dto.RequestConsultation;
import com.MedicoApp.AppMed.Consultation.Service.ConsultationServiceImpl;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("med/consulta")
@SecurityRequirement(name = "bearer-key")
public class consultationController {

    @Autowired
    private ConsultationServiceImpl consultationService;

    @PostMapping
   @Transactional
    public ResponseEntity<?> agendar(@RequestBody @Validated RequestConsultation dados) {
       var dto = consultationService.agendar(dados);
        return ResponseEntity.ok(dto);
    }
}

package com.MedicoApp.AppMed.Patient.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestPacient {

    private Long id;

    private String name;

    private String email;

    private String phone;

    private String cpf;
}

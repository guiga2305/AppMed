package com.MedicoApp.AppMed.Patient.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestPacientUpdate {
    private Long id;

    private String name;

    private String cpf;

    private String phone;

    private String specialty;

    private String crm;

    private Boolean ativo;
}

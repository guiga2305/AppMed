package com.MedicoApp.AppMed.Doctor.Dto;

import com.MedicoApp.AppMed.Doctor.Especialidade;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseDoctor {
    private Long id;

    private String name;

    private String cpf;

    private String phone;

    private Especialidade especialidade;

    private String crm;
}

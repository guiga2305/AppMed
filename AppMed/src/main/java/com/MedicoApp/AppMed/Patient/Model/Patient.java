package com.MedicoApp.AppMed.Patient.Model;

import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctor;
import com.MedicoApp.AppMed.Patient.DTO.RequestPacient;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "patients")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Patient {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    private String email;

    private String phone;

    private String cpf;

    @Column(name = "ativo")
    private Boolean ativo;

    public Patient(RequestPacient dados) {
        this.nome = dados.getName();
        this.cpf = dados.getCpf();
        this.phone = dados.getPhone();
        this.email = dados.getEmail();
        this.ativo = true;
    }

}

package com.MedicoApp.AppMed.Doctor.Model;

import com.MedicoApp.AppMed.Doctor.Dto.RequestDoctor;
import com.MedicoApp.AppMed.Doctor.Especialidade;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "users")
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "CPF" , length = 14)
    private String cpf;

    @Column(name = "phone", length = 50)
    private String phone;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Column(name = "CRM")
    private String crm;

    @Column(nullable = false)
    private Boolean ativo = true;

    public Doctor(RequestDoctor dados) {
        this.name = dados.getName();
        this.cpf = dados.getCpf();
        this.phone = dados.getPhone();
        this.especialidade = dados.getEspecialidade();
        this.crm = dados.getCrm();
        this.ativo = true;
    }
}

package com.MedicoApp.AppMed.Doctor.Repository;

import com.MedicoApp.AppMed.Doctor.Especialidade;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.time.DayOfWeek;
import java.time.LocalDate;

import java.time.temporal.TemporalAdjusters;

import static org.assertj.core.api.Assertions.assertThat;


@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@ActiveProfiles("test")
class DoctorRepositoryTest {

    @Autowired
    private DoctorRepository doctorRepository;

    @Autowired
    private TestEntityManager em;

    @Test
    @DisplayName("Deveria devolver null quando, o único médico cadastrado não está disponível na data")
    void doctorAleatorioCenario1() {
       var proximaSegunda = LocalDate.now()
               .with(TemporalAdjusters.next(DayOfWeek.MONDAY))
               .atTime(10,0);
        var medicoLivre = doctorRepository.DoctorAleatorio(Especialidade.CARDIOLOGIA, proximaSegunda);
        assertThat(medicoLivre).isNull();




        
    }
}
package com.MedicoApp.AppMed.Usuario;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RequestUsuario {

    private String login;

    private String senha;
}

package com.MedicoApp.AppMed.Usuario;

import com.MedicoApp.AppMed.Infra.Security.RequestTokenJWT;
import com.MedicoApp.AppMed.Infra.Security.TokenService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class AutenticacaoController {

    @Autowired
    private AuthenticationManager manager;

    @Autowired
    private TokenService tokenService;

    @PostMapping
    public ResponseEntity efetuarLogin(@RequestBody  RequestUsuario request){
       try{
        var authenticationToken = new UsernamePasswordAuthenticationToken(request.getLogin(), request.getSenha());
        var authentication =  manager.authenticate(authenticationToken);

        var tokenJWT = tokenService.gerarToken((Usuario) authentication.getPrincipal());

        return ResponseEntity.ok(new RequestTokenJWT(tokenJWT));
       }catch(Exception e){
           e.printStackTrace();
           return ResponseEntity.badRequest().body(e.getMessage());
       }
    }
}

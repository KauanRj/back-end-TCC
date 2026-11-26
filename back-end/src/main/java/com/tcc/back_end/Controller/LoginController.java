package com.tcc.back_end.Controller;

import com.tcc.back_end.DTO.LoginRequest;
import com.tcc.back_end.DTO.LoginResponse;
import com.tcc.back_end.Model.Team;
import com.tcc.back_end.Service.LoginService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/edu")
public class LoginController {

    private final LoginService loginService;

    public LoginController(LoginService loginService) {
        this.loginService = loginService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {

        try {
            Team team = loginService.autenticar(
                    request.getIdentificador(),
                    request.getSenha()
            );

            LoginResponse resposta = new LoginResponse(
                    team.getMatricula(),
                    team.getNome(),
                    team.getEmail(),
                    team.getTipoAcesso()
            );

            return ResponseEntity.ok(resposta);

        } catch (RuntimeException e) {
            return ResponseEntity.status(401).body(e.getMessage());
        }
    }
}
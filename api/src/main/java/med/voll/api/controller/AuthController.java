package med.voll.api.controller;

import jakarta.validation.Valid;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.usuario.LoginResponse;
import med.voll.api.dto.devolve.usuario.RegistroResponse;
import med.voll.api.dto.recebe.usuario.LoginDto;
import med.voll.api.dto.recebe.usuario.RegistroDto;
import med.voll.api.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@RequestBody @Valid LoginDto loginDto){

        return ResponseEntity.status(HttpStatus.OK).body(authService.login(loginDto));
    }

    @PostMapping("/registro")
    public ResponseEntity<ApiResponse<RegistroResponse>> registro(@RequestBody @Valid RegistroDto registroDto){

        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registro(registroDto));
    }
}

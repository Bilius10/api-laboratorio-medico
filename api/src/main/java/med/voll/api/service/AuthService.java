package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.usuario.LoginResponse;
import med.voll.api.dto.devolve.usuario.RegistroResponse;
import med.voll.api.dto.recebe.usuario.LoginDto;
import med.voll.api.dto.recebe.usuario.RegistroDto;
import med.voll.api.entity.UsuarioEntity;
import med.voll.api.exception.usuario.UsuarioExistsException;
import med.voll.api.infra.security.TokenService;
import med.voll.api.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private AuthenticationManager authenticationManager;
    @Autowired
    private TokenService tokenService;
    @Autowired
    private UsuarioRepository usuarioRepository;

    public ApiResponse<LoginResponse> login(LoginDto loginDto){
        var token = new UsernamePasswordAuthenticationToken(loginDto.login(), loginDto.senha());
        var authentication = authenticationManager.authenticate(token);

        String tokenGerado = tokenService.gerarToken((UsuarioEntity) authentication.getPrincipal());

        return new ApiResponse<>(HttpStatus.OK, "Token Gerado com sucesso", new LoginResponse(tokenGerado));
    }

    public ApiResponse<RegistroResponse> registro(RegistroDto registroDto){

        UserDetails byLogin = usuarioRepository.findByLogin(registroDto.login());

        if(byLogin != null){
            throw new UsuarioExistsException("Nome de usuario ja utilizado");
        }

        String encode = new BCryptPasswordEncoder().encode(registroDto.senha());
        UsuarioEntity usuarioEntity = new UsuarioEntity(registroDto, encode);

        usuarioRepository.save(usuarioEntity);

        return new ApiResponse<>(HttpStatus.CREATED, "Usuario registrado com sucesso", new RegistroResponse(usuarioEntity.getUsername()));
    }
}

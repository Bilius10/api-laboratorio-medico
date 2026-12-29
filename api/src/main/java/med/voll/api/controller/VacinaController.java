package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaCreatedResponse;
import med.voll.api.dto.devolve.vacina.VacinaListResponse;
import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;
import med.voll.api.service.VacinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("vacinas")
@SecurityRequirement(name = "bearer-key")
public class VacinaController {

    @Autowired
    private VacinaService vacinaService;

    @PostMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<VacinaCreatedResponse>> cadastrar(@RequestBody @Valid DadosCadastroVacina dadosCadastroVacina) {
        return ResponseEntity.status(HttpStatus.CREATED).body(vacinaService.cadastrar(dadosCadastroVacina));
    }

    @GetMapping
    @PreAuthorize("hasRole('VISITANTE')")
    public ResponseEntity<ApiResponse<List<VacinaListResponse>>> listar() {
        return ResponseEntity.status(HttpStatus.OK).body(vacinaService.listar());
    }
}

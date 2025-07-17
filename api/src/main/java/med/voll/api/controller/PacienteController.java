package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.paciente.PacienteCreatedResponse;
import med.voll.api.dto.devolve.paciente.PacienteDeleteResponse;
import med.voll.api.dto.devolve.paciente.PacienteListResponse;
import med.voll.api.dto.devolve.paciente.PacienteUpdateResponse;
import med.voll.api.dto.recebe.paciente.DadosAtualizarPaciente;
import med.voll.api.dto.recebe.paciente.DadosCadastroPaciente;
import med.voll.api.entity.PacienteEntity;
import med.voll.api.service.PacienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import java.util.List;


@RestController
@RequestMapping("pacientes")
@SecurityRequirement(name = "bearer-key")
public class PacienteController {

    @Autowired
    private PacienteService pacienteService;

    @PostMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<PacienteCreatedResponse>> cadastrar(@RequestBody @Valid DadosCadastroPaciente dadosCadastroPaciente){
        PacienteEntity pacienteEntity = new PacienteEntity(dadosCadastroPaciente);

        return ResponseEntity.status(HttpStatus.CREATED).body(pacienteService.cadastrar(pacienteEntity));
    }

    @GetMapping
    @PreAuthorize("hasRole('VISITANTE')")
    public ResponseEntity<ApiResponse<List<PacienteListResponse>>> listar(){
        return ResponseEntity.status(HttpStatus.OK).body(pacienteService.listar());
    }

    @PutMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<PacienteUpdateResponse>> atualizar(@RequestBody @Valid DadosAtualizarPaciente dadosAtualizarPaciente){

        return ResponseEntity.status(HttpStatus.OK).body(pacienteService.atualizar(dadosAtualizarPaciente));
    }

    @DeleteMapping("/{id}")
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<PacienteDeleteResponse>> excluir(@PathVariable Long id){

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(pacienteService.excluir(id));
    }
}

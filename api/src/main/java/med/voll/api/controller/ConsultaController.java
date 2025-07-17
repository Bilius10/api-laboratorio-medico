package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.consulta.ConsultaCreatedResponse;
import med.voll.api.dto.devolve.consulta.ConsultaListResponse;
import med.voll.api.dto.devolve.consulta.ConsultaUpdateResponse;
import med.voll.api.dto.recebe.consulta.DadosAtualizacaoConsulta;
import med.voll.api.dto.recebe.consulta.DadosCadastroConsulta;
import med.voll.api.service.ConsultaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("consultas")
@SecurityRequirement(name = "bearer-key")
public class ConsultaController {

    @Autowired
    private ConsultaService consultaService;

    @PostMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<ConsultaCreatedResponse>> marcarConsulta(@RequestBody @Valid DadosCadastroConsulta dadosCadastroConsulta){
        return ResponseEntity.status(HttpStatus.CREATED).body(consultaService.agendarConsulta(dadosCadastroConsulta));
    }

    @GetMapping
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<List<ConsultaListResponse>>> listar(){
        return ResponseEntity.status(HttpStatus.OK).body(consultaService.listar());
    }

    @PutMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<ConsultaUpdateResponse>> atualizar(@RequestBody @Valid DadosAtualizacaoConsulta dadosAtualizacaoConsulta){
        return ResponseEntity.status(HttpStatus.OK).body(consultaService.atualizar(dadosAtualizacaoConsulta));
    }

    @DeleteMapping("/{id}")
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<LocalDateTime>> deletar(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(consultaService.deletar(id));
    }

}

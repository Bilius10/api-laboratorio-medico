package med.voll.api.controller;

import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.medico.MedicoCreatedResponse;
import med.voll.api.dto.devolve.medico.MedicoDeleteResponse;
import med.voll.api.dto.devolve.medico.MedicoEspecialidadeResponse;
import med.voll.api.dto.devolve.medico.MedicoListResponse;
import med.voll.api.dto.devolve.medico.MedicoUpdateResponse;
import med.voll.api.dto.recebe.medico.DadosAtualizacaoMedico;
import med.voll.api.dto.recebe.medico.DadosCadastroMedico;
import med.voll.api.service.MedicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("medicos")
@SecurityRequirement(name = "bearer-key")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @PostMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<MedicoCreatedResponse>> cadastrar(@RequestBody @Valid DadosCadastroMedico dadosCadastroMedico){

        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.cadastrar(dadosCadastroMedico));

    }

    @GetMapping
    @PreAuthorize("hasRole('VISITANTE')")
    public ResponseEntity<ApiResponse<List<MedicoListResponse>>> listar(){
        return ResponseEntity.status(HttpStatus.OK).body(medicoService.listar());
    }

    @GetMapping("/especialidade/{especialidade}")
    @PreAuthorize("hasRole('VISITANTE')")
    public ResponseEntity<ApiResponse<List<MedicoEspecialidadeResponse>>> listarPorEspecialidade(@PathVariable String especialidade){
        return ResponseEntity.status(HttpStatus.OK).body(medicoService.listarPorEspecialidade(especialidade));
    }

    @PutMapping
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<MedicoUpdateResponse>> atualizar(@RequestBody @Valid DadosAtualizacaoMedico dadosAtualizacaoMedico){

        return ResponseEntity.status(HttpStatus.OK).body(medicoService.atualizar(dadosAtualizacaoMedico));
    }

    @DeleteMapping("/{id}")
    @Transactional
    @PreAuthorize("hasRole('SECRETARIA')")
    public ResponseEntity<ApiResponse<MedicoDeleteResponse>> deletar(@PathVariable Long id){

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body(medicoService.deletar(id));
    }
}

package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.paciente.PacienteCreatedResponse;
import med.voll.api.dto.devolve.paciente.PacienteDeleteResponse;
import med.voll.api.dto.devolve.paciente.PacienteListResponse;
import med.voll.api.dto.devolve.paciente.PacienteUpdateResponse;
import med.voll.api.dto.recebe.paciente.DadosAtualizarPaciente;
import med.voll.api.entity.PacienteEntity;
import med.voll.api.exception.paciente.PacienteNotFoundException;
import med.voll.api.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    public ApiResponse<PacienteCreatedResponse> cadastrar(PacienteEntity pacienteEntity){
        PacienteEntity pacienteCadastrado = pacienteRepository.save(pacienteEntity);

        PacienteCreatedResponse pacienteCreatedResponse = new PacienteCreatedResponse(pacienteCadastrado.getNome(),
                pacienteCadastrado.getEmail(),
                pacienteCadastrado.getTelefone());

        return new ApiResponse<>(HttpStatus.OK, "Paciente criado com sucesso", pacienteCreatedResponse);
    }

    public ApiResponse<List<PacienteListResponse>> listar(){
        List<PacienteEntity> allByAtivoTrue = pacienteRepository.findAllByAtivoTrue();

        List<PacienteListResponse> responseList = allByAtivoTrue.stream()
                .map(paciente -> new PacienteListResponse(
                        paciente.getId(),
                        paciente.getNome(),
                        paciente.getEmail(),
                        paciente.getTelefone(),
                        paciente.getCpf()
                ))
                .toList();

        return new ApiResponse<>(HttpStatus.OK, "Pacientes com o status ativo true", responseList);
    }

    public ApiResponse<PacienteUpdateResponse> atualizar(DadosAtualizarPaciente dados){
        Optional<PacienteEntity> pacienteById = pacienteRepository.findById(dados.id());

        if(pacienteById.isEmpty()){
            throw new PacienteNotFoundException("Paciente não encontrado");
        }

        pacienteById.get().atualizarPaciente(dados);
        pacienteRepository.save(pacienteById.get());

        PacienteUpdateResponse pacienteUpdateResponse = new PacienteUpdateResponse(pacienteById.get().getId(),
                pacienteById.get().getNome(),
                pacienteById.get().getEmail(),
                pacienteById.get().getTelefone());

        return new ApiResponse<>(HttpStatus.ACCEPTED, "Paciente atualizado com sucesso", pacienteUpdateResponse);
    }

    public ApiResponse<PacienteDeleteResponse> excluir(Long id){
        Optional<PacienteEntity> pacienteById = pacienteRepository.findById(id);

        if(pacienteById.isEmpty()){
            throw new PacienteNotFoundException("Paciente não encontrado");
        }

        pacienteRepository.delete(pacienteById.get());

        return new ApiResponse<>(HttpStatus.NO_CONTENT, "Paciente excluido com sucesso", new PacienteDeleteResponse(pacienteById.get().getNome()));
    }

    public Optional<PacienteEntity> procurarPacientePorCpf(String cpf){
        return pacienteRepository.findByCpfAndAtivoTrue(cpf);
    }

}

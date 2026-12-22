package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.medico.MedicoCreatedResponse;
import med.voll.api.dto.devolve.medico.MedicoDeleteResponse;
import med.voll.api.dto.devolve.medico.MedicoEspecialidadeResponse;
import med.voll.api.dto.devolve.medico.MedicoListResponse;
import med.voll.api.dto.devolve.medico.MedicoUpdateResponse;
import med.voll.api.dto.recebe.medico.DadosAtualizacaoMedico;
import med.voll.api.dto.recebe.medico.DadosCadastroMedico;
import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import med.voll.api.exception.medico.EspecialidadeNotFoundException;
import med.voll.api.exception.medico.MedicoNotFoundException;
import med.voll.api.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Locale;
import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    public ApiResponse<MedicoCreatedResponse> cadastrar(DadosCadastroMedico medico){

        if(!Especialidade.verify(medico.especialidade().toUpperCase())){
            throw new EspecialidadeNotFoundException("Especialidade invalida");
        }

        MedicoEntity medicoEntity = new MedicoEntity(medico);

        MedicoEntity medicoCadastrado = medicoRepository.save(medicoEntity);

        MedicoCreatedResponse medicoCreatedResponse = new MedicoCreatedResponse(
                medicoCadastrado.getNome(),
                medicoCadastrado.getEmail(),
                medicoCadastrado.getTelefone());

        return new ApiResponse<>(HttpStatus.CREATED, "Medico criado com sucesso", medicoCreatedResponse);
    }

    public ApiResponse<List<MedicoListResponse>> listar(){

        List<MedicoEntity> allByAtivoTrue = medicoRepository.findAllByAtivoTrue();

        List<MedicoListResponse> responseList = allByAtivoTrue.stream()
                .map(medico -> new MedicoListResponse(
                        medico.getId(),
                        medico.getNome(),
                        medico.getEmail(),
                        medico.getTelefone(),
                        medico.getEspecialidade(),
                        medico.getCrm()
                ))
                .toList();

        return new ApiResponse<>(HttpStatus.OK, "Medicos com o status ativo true", responseList);
    }

    public ApiResponse<List<MedicoEspecialidadeResponse>> listarPorEspecialidade(String especialidade){

        if(especialidade == null){
            throw new EspecialidadeNotFoundException("Especialidade invalida");
        }

        String normalizada = especialidade.trim().toUpperCase(Locale.ROOT);

        if(!Especialidade.verify(normalizada)){
            throw new EspecialidadeNotFoundException("Especialidade invalida");
        }

        Especialidade especialidadeEnum = Especialidade.valueOf(normalizada);

        List<MedicoEspecialidadeResponse> responseList = medicoRepository
                .findAllByEspecialidadeAndAtivoTrue(especialidadeEnum)
                .stream()
                .map(medico -> new MedicoEspecialidadeResponse(
                        medico.getNome(),
                        medico.getEmail(),
                        medico.getTelefone()
                ))
                .toList();

        return new ApiResponse<>(HttpStatus.OK, "Medicos ativos da especialidade " + normalizada, responseList);
    }

    public ApiResponse<MedicoUpdateResponse> atualizar(DadosAtualizacaoMedico dados){
        Optional<MedicoEntity> medicoById = medicoRepository.findById(dados.id());

        if(medicoById.isEmpty()){
            throw new MedicoNotFoundException("Medico não encontrado");
        }

        medicoById.get().atualizarMedico(dados);
        medicoRepository.save(medicoById.get());

        MedicoUpdateResponse medicoUpdateResponse = new MedicoUpdateResponse(medicoById.get().getId(),
                medicoById.get().getNome(),
                medicoById.get().getEmail(),
                medicoById.get().getTelefone());

        return new ApiResponse<>(HttpStatus.ACCEPTED, "Medico atualizado com sucesso", medicoUpdateResponse);
    }

    public ApiResponse<MedicoDeleteResponse> deletar(Long id){
        Optional<MedicoEntity> medicoById = medicoRepository.findById(id);

        if(medicoById.isEmpty()){
            throw new MedicoNotFoundException("Medico não encontrado");
        }

        medicoRepository.delete(medicoById.get());

        return new ApiResponse<>(HttpStatus.NO_CONTENT, "Medico excluido com sucesso", new MedicoDeleteResponse(medicoById.get().getNome()));
    }

    public Optional<MedicoEntity> procurarMedicoPorCrm(String crm){

        return medicoRepository.findByCrmAndAtivoTrue(crm);
    }

}

package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaCreatedResponse;
import med.voll.api.dto.devolve.vacina.VacinaListResponse;
import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;
import med.voll.api.entity.VacinaEntity;
import med.voll.api.repository.VacinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class VacinaService {

    @Autowired
    private VacinaRepository vacinaRepository;

    public ApiResponse<VacinaCreatedResponse> cadastrar(DadosCadastroVacina dados) {
        VacinaEntity entidade = new VacinaEntity(dados);
        VacinaEntity salva = vacinaRepository.save(entidade);
        VacinaCreatedResponse response = toCreatedResponse(salva);

        return new ApiResponse<>(HttpStatus.CREATED, "Vacina criada com sucesso", response);
    }

    public ApiResponse<List<VacinaListResponse>> listar() {
        List<VacinaListResponse> responseList = vacinaRepository.findAllByAtivoTrue().stream()
                .map(this::toListResponse)
                .toList();

        return new ApiResponse<>(HttpStatus.OK, "Vacinas com o status ativo true", responseList);
    }

    private VacinaListResponse toListResponse(VacinaEntity vacina) {
        return new VacinaListResponse(
                vacina.getId(),
                vacina.getNome(),
                vacina.getQuantidade(),
                vacina.getValorUnitario(),
                vacina.getDataValidade(),
                vacina.getDataFabricacao(),
                vacina.getAtivo(),
                vacina.getNomeFabricante()
        );
    }

    private VacinaCreatedResponse toCreatedResponse(VacinaEntity vacina) {
        return new VacinaCreatedResponse(
                vacina.getId(),
                vacina.getNome(),
                vacina.getQuantidade(),
                vacina.getValorUnitario(),
                vacina.getDataValidade(),
                vacina.getDataFabricacao(),
                vacina.getNomeFabricante()
        );
    }
}

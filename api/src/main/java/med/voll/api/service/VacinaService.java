package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaCreatedResponse;
import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;
import med.voll.api.entity.VacinaEntity;
import med.voll.api.repository.VacinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

@Service
public class VacinaService {

    @Autowired
    private VacinaRepository vacinaRepository;

    public ApiResponse<VacinaCreatedResponse> cadastrar(DadosCadastroVacina dados){

        VacinaEntity vacinaEntity = new VacinaEntity(dados);

        VacinaEntity vacinaCadastrada = vacinaRepository.save(vacinaEntity);

        VacinaCreatedResponse vacinaCreatedResponse = new VacinaCreatedResponse(
                vacinaCadastrada.getId(),
                vacinaCadastrada.getNome(),
                vacinaCadastrada.getQuantidade(),
                vacinaCadastrada.getValorUnitario(),
                vacinaCadastrada.getDataValidade(),
                vacinaCadastrada.getDataFabricacao(),
                vacinaCadastrada.getNomeFabricante());

        return new ApiResponse<>(HttpStatus.CREATED, "Vacina criada com sucesso", vacinaCreatedResponse);
    }

}

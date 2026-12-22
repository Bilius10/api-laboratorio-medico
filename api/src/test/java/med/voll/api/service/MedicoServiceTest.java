package med.voll.api.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.medico.MedicoEspecialidadeResponse;
import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import med.voll.api.exception.medico.EspecialidadeNotFoundException;
import med.voll.api.repository.MedicoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Map;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    private final ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @ParameterizedTest
    @ValueSource(strings = {"cardiologia", "CARDIOLOGIA", "CaRdIoLoGiA", " cardiologia "})
    @DisplayName("Deve listar medicos ativos da especialidade ignorando caixa e espacos")
    void deveListarMedicosAtivosIgnorandoCaixa(String entrada) {
        MedicoEntity medico = new MedicoEntity(1L, "Ana Cardio", "ana.cardio@voll.med", "100001",
                "11999990001", Especialidade.CARDIOLOGIA, null, true);
        when(medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.CARDIOLOGIA))
                .thenReturn(List.of(medico));

        ApiResponse<List<MedicoEspecialidadeResponse>> response = medicoService.listarPorEspecialidade(entrada);

        verify(medicoRepository).findAllByEspecialidadeAndAtivoTrue(Especialidade.CARDIOLOGIA);

        Map<String, Object> json = paraMapa(response);
        assertThat(String.valueOf(json.get("status"))).isIn("OK", "200");
        assertThat(json.get("message")).isEqualTo("Medicos ativos da especialidade CARDIOLOGIA");

        List<Map<String, Object>> data = dados(json);
        assertThat(data).hasSize(1);
        assertThat(data.get(0))
                .containsOnlyKeys("nome", "email", "telefone")
                .containsEntry("nome", "Ana Cardio")
                .containsEntry("email", "ana.cardio@voll.med")
                .containsEntry("telefone", "11999990001");
    }

    @Test
    @DisplayName("Deve retornar lista vazia com status OK para especialidade valida sem medicos")
    void deveRetornarListaVaziaParaEspecialidadeSemMedicos() {
        when(medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.GINECOLOGIA))
                .thenReturn(List.of());

        ApiResponse<List<MedicoEspecialidadeResponse>> response = medicoService.listarPorEspecialidade("ginecologia");

        Map<String, Object> json = paraMapa(response);
        assertThat(String.valueOf(json.get("status"))).isIn("OK", "200");
        assertThat(dados(json)).isEmpty();
        verify(medicoRepository).findAllByEspecialidadeAndAtivoTrue(Especialidade.GINECOLOGIA);
    }

    @ParameterizedTest
    @ValueSource(strings = {"pediatria", "", "   "})
    @DisplayName("Deve lancar EspecialidadeNotFoundException para especialidade invalida ou em branco")
    void deveLancarExcecaoParaEspecialidadeInvalida(String entrada) {
        assertThrows(EspecialidadeNotFoundException.class,
                () -> medicoService.listarPorEspecialidade(entrada));

        verifyNoInteractions(medicoRepository);
    }

    @Test
    @DisplayName("Deve lancar EspecialidadeNotFoundException para especialidade nula")
    void deveLancarExcecaoParaEspecialidadeNula() {
        assertThrows(EspecialidadeNotFoundException.class,
                () -> medicoService.listarPorEspecialidade(null));

        verifyNoInteractions(medicoRepository);
    }

    private Map<String, Object> paraMapa(ApiResponse<?> response) {
        return objectMapper.convertValue(response, new TypeReference<Map<String, Object>>() { });
    }

    @SuppressWarnings("unchecked")
    private List<Map<String, Object>> dados(Map<String, Object> json) {
        return (List<Map<String, Object>>) json.get("data");
    }
}

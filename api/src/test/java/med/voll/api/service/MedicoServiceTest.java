package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.medico.MedicoEspecialidadeResponse;
import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import med.voll.api.exception.medico.EspecialidadeNotFoundException;
import med.voll.api.repository.MedicoRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    @DisplayName("Deve retornar nome, email, telefone e crm dos medicos ativos da especialidade informada")
    void deveRetornarMedicosAtivosDaEspecialidade() {
        MedicoEntity medico1 = new MedicoEntity(1L, "Joao Silva", "joao@voll.med", "123456", "11999990001", Especialidade.CARDIOLOGIA, null, true);
        MedicoEntity medico2 = new MedicoEntity(2L, "Maria Souza", "maria@voll.med", "654321", "11999990002", Especialidade.CARDIOLOGIA, null, true);
        when(medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.CARDIOLOGIA))
                .thenReturn(List.of(medico1, medico2));

        ApiResponse<List<MedicoEspecialidadeResponse>> response = medicoService.listarPorEspecialidade("cardiologia");

        assertEquals(HttpStatus.OK, response.status());
        assertEquals(2, response.data().size());

        MedicoEspecialidadeResponse primeiro = response.data().get(0);
        assertEquals("Joao Silva", primeiro.nome());
        assertEquals("joao@voll.med", primeiro.email());
        assertEquals("11999990001", primeiro.telefone());
        assertEquals("123456", primeiro.crm());

        MedicoEspecialidadeResponse segundo = response.data().get(1);
        assertEquals("Maria Souza", segundo.nome());
        assertEquals("maria@voll.med", segundo.email());
        assertEquals("11999990002", segundo.telefone());
        assertEquals("654321", segundo.crm());

        verify(medicoRepository).findAllByEspecialidadeAndAtivoTrue(Especialidade.CARDIOLOGIA);
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando nao ha medicos ativos na especialidade")
    void deveRetornarListaVaziaQuandoNaoHaMedicosNaEspecialidade() {
        when(medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.ORTOPEDIA))
                .thenReturn(List.of());

        ApiResponse<List<MedicoEspecialidadeResponse>> response = assertDoesNotThrow(
                () -> medicoService.listarPorEspecialidade("ORTOPEDIA"));

        assertEquals(HttpStatus.OK, response.status());
        assertNotNull(response.data());
        assertTrue(response.data().isEmpty());
        verify(medicoRepository).findAllByEspecialidadeAndAtivoTrue(Especialidade.ORTOPEDIA);
    }

    @Test
    @DisplayName("Deve lancar excecao quando a especialidade for invalida")
    void deveLancarExcecaoQuandoEspecialidadeInvalida() {
        EspecialidadeNotFoundException exception = assertThrows(EspecialidadeNotFoundException.class,
                () -> medicoService.listarPorEspecialidade("PEDIATRIA"));

        assertEquals("Especialidade invalida", exception.getMessage());
        verifyNoInteractions(medicoRepository);
    }

    @Test
    @DisplayName("Deve lancar excecao quando a especialidade for nula ou vazia")
    void deveLancarExcecaoQuandoEspecialidadeNulaOuVazia() {
        EspecialidadeNotFoundException excecaoNula = assertThrows(EspecialidadeNotFoundException.class,
                () -> medicoService.listarPorEspecialidade(null));
        EspecialidadeNotFoundException excecaoVazia = assertThrows(EspecialidadeNotFoundException.class,
                () -> medicoService.listarPorEspecialidade("  "));

        assertEquals("Especialidade invalida", excecaoNula.getMessage());
        assertEquals("Especialidade invalida", excecaoVazia.getMessage());
        verifyNoInteractions(medicoRepository);
    }
}

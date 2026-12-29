package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaListResponse;
import med.voll.api.entity.VacinaEntity;
import med.voll.api.repository.VacinaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class VacinaServiceTest {

    @Mock
    private VacinaRepository vacinaRepository;

    @InjectMocks
    private VacinaService vacinaService;

    @Test
    @DisplayName("Deve retornar vacinas ativas com todos os campos mapeados")
    void deveRetornarVacinasAtivasComCamposMapeados() {
        LocalDate dataValidade = LocalDate.of(2027, 6, 15);
        LocalDate dataFabricacao = LocalDate.of(2026, 1, 10);
        BigDecimal valorUnitario = new BigDecimal("25.50");
        VacinaEntity vacina = new VacinaEntity(1L, "BCG", 100, valorUnitario,
                dataValidade, dataFabricacao, true, "Pfizer");
        when(vacinaRepository.findAllByAtivoTrue()).thenReturn(List.of(vacina));

        ApiResponse<List<VacinaListResponse>> response = vacinaService.listar();

        assertEquals(HttpStatus.OK, response.status());
        assertEquals(1, response.data().size());
        VacinaListResponse item = response.data().get(0);
        assertEquals(1L, item.id());
        assertEquals("BCG", item.nome());
        assertEquals(100, item.quantidade());
        assertEquals(valorUnitario, item.valorUnitario());
        assertEquals(dataValidade, item.dataValidade());
        assertEquals(dataFabricacao, item.dataFabricacao());
        assertTrue(item.ativo());
        assertEquals("Pfizer", item.nomeFabricante());
        verify(vacinaRepository).findAllByAtivoTrue();
    }

    @Test
    @DisplayName("Deve retornar lista vazia quando nao ha vacinas ativas")
    void deveRetornarListaVaziaQuandoNaoHaVacinasAtivas() {
        when(vacinaRepository.findAllByAtivoTrue()).thenReturn(List.of());

        ApiResponse<List<VacinaListResponse>> response = vacinaService.listar();

        assertEquals(HttpStatus.OK, response.status());
        assertNotNull(response.data());
        assertTrue(response.data().isEmpty());
        verify(vacinaRepository).findAllByAtivoTrue();
    }
}

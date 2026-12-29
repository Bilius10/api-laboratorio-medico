package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaCreatedResponse;
import med.voll.api.dto.devolve.vacina.VacinaListResponse;
import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;
import med.voll.api.entity.VacinaEntity;
import med.voll.api.repository.VacinaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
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

    @Test
    @DisplayName("Deve cadastrar vacina com sucesso e retornar CREATED")
    void deveCadastrarVacinaComSucessoERetornarCreated() {
        LocalDate dataValidade = LocalDate.of(2027, 6, 15);
        LocalDate dataFabricacao = LocalDate.of(2026, 1, 10);
        BigDecimal valorUnitario = new BigDecimal("25.50");
        DadosCadastroVacina dados = new DadosCadastroVacina("BCG", 100, valorUnitario,
                dataValidade, dataFabricacao, "Pfizer");
        VacinaEntity salva = new VacinaEntity(1L, "BCG", 100, valorUnitario,
                dataValidade, dataFabricacao, true, "Pfizer");
        when(vacinaRepository.save(any(VacinaEntity.class))).thenReturn(salva);

        ApiResponse<VacinaCreatedResponse> response = vacinaService.cadastrar(dados);

        assertEquals(HttpStatus.CREATED, response.status());
        assertEquals("Vacina criada com sucesso", response.message());
        VacinaCreatedResponse data = response.data();
        assertNotNull(data);
        assertEquals(1L, data.id());
        assertEquals("BCG", data.nome());
        assertEquals(100, data.quantidade());
        assertEquals(valorUnitario, data.valorUnitario());
        assertEquals(dataValidade, data.dataValidade());
        assertEquals(dataFabricacao, data.dataFabricacao());
        assertEquals("Pfizer", data.nomeFabricante());
        verify(vacinaRepository).save(any(VacinaEntity.class));
    }

    @Test
    @DisplayName("Deve salvar entidade com ativo true e campos do DTO")
    void deveSalvarEntidadeComAtivoTrueECamposDoDto() {
        LocalDate dataValidade = LocalDate.of(2027, 6, 15);
        LocalDate dataFabricacao = LocalDate.of(2026, 1, 10);
        BigDecimal valorUnitario = new BigDecimal("25.50");
        DadosCadastroVacina dados = new DadosCadastroVacina("BCG", 100, valorUnitario,
                dataValidade, dataFabricacao, "Pfizer");
        when(vacinaRepository.save(any(VacinaEntity.class))).thenAnswer(invocation -> invocation.getArgument(0));

        vacinaService.cadastrar(dados);

        ArgumentCaptor<VacinaEntity> captor = ArgumentCaptor.forClass(VacinaEntity.class);
        verify(vacinaRepository).save(captor.capture());
        VacinaEntity capturada = captor.getValue();
        assertNull(capturada.getId());
        assertTrue(capturada.getAtivo());
        assertEquals("BCG", capturada.getNome());
        assertEquals(100, capturada.getQuantidade());
        assertEquals(valorUnitario, capturada.getValorUnitario());
        assertEquals(dataValidade, capturada.getDataValidade());
        assertEquals(dataFabricacao, capturada.getDataFabricacao());
        assertEquals("Pfizer", capturada.getNomeFabricante());
    }

    @Test
    @DisplayName("Deve cadastrar vacina sem datas e sem fabricante")
    void deveCadastrarVacinaSemDatasESemFabricante() {
        BigDecimal valorUnitario = new BigDecimal("10.00");
        DadosCadastroVacina dados = new DadosCadastroVacina("Hepatite B", 0, valorUnitario,
                null, null, null);
        VacinaEntity salva = new VacinaEntity(2L, "Hepatite B", 0, valorUnitario,
                null, null, true, null);
        when(vacinaRepository.save(any(VacinaEntity.class))).thenReturn(salva);

        ApiResponse<VacinaCreatedResponse> response = vacinaService.cadastrar(dados);

        assertEquals(HttpStatus.CREATED, response.status());
        VacinaCreatedResponse data = response.data();
        assertNotNull(data);
        assertEquals(2L, data.id());
        assertEquals("Hepatite B", data.nome());
        assertEquals(0, data.quantidade());
        assertEquals(valorUnitario, data.valorUnitario());
        assertNull(data.dataValidade());
        assertNull(data.dataFabricacao());
        assertNull(data.nomeFabricante());
        verify(vacinaRepository).save(any(VacinaEntity.class));
    }
}

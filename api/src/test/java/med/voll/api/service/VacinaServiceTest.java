package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.vacina.VacinaCreatedResponse;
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
    @DisplayName("Deve cadastrar vacina e retornar ApiResponse CREATED com os dados salvos")
    void deveCadastrarVacinaERetornarApiResponseCreated() {
        LocalDate dataValidade = LocalDate.now().plusYears(1);
        LocalDate dataFabricacao = LocalDate.now().minusMonths(1);
        DadosCadastroVacina dados = new DadosCadastroVacina("BCG", 100, new BigDecimal("25.50"), dataValidade, dataFabricacao, "Butantan");
        VacinaEntity vacinaSalva = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), dataValidade, dataFabricacao, true, "Butantan");
        when(vacinaRepository.save(any(VacinaEntity.class))).thenReturn(vacinaSalva);

        ApiResponse<VacinaCreatedResponse> response = vacinaService.cadastrar(dados);

        assertEquals(HttpStatus.CREATED, response.status());
        assertEquals("Vacina criada com sucesso", response.message());
        assertNotNull(response.data());
        assertEquals(1L, response.data().id());
        assertEquals("BCG", response.data().nome());
        assertEquals(100, response.data().quantidade());
        assertEquals(new BigDecimal("25.50"), response.data().valorUnitario());
        assertEquals(dataValidade, response.data().dataValidade());
        assertEquals(dataFabricacao, response.data().dataFabricacao());
        assertEquals("Butantan", response.data().nomeFabricante());
    }

    @Test
    @DisplayName("Deve salvar a entidade com ativo true e os campos do DTO")
    void deveSalvarEntidadeComAtivoTrueECamposDoDto() {
        LocalDate dataValidade = LocalDate.now().plusYears(2);
        LocalDate dataFabricacao = LocalDate.now().minusDays(10);
        DadosCadastroVacina dados = new DadosCadastroVacina("Hepatite B", 50, new BigDecimal("80.00"), dataValidade, dataFabricacao, "Fiocruz");
        VacinaEntity vacinaSalva = new VacinaEntity(5L, "Hepatite B", 50, new BigDecimal("80.00"), dataValidade, dataFabricacao, true, "Fiocruz");
        when(vacinaRepository.save(any(VacinaEntity.class))).thenReturn(vacinaSalva);

        vacinaService.cadastrar(dados);

        ArgumentCaptor<VacinaEntity> captor = ArgumentCaptor.forClass(VacinaEntity.class);
        verify(vacinaRepository).save(captor.capture());
        VacinaEntity entidadeEnviada = captor.getValue();

        assertNull(entidadeEnviada.getId());
        assertTrue(entidadeEnviada.getAtivo());
        assertEquals(dados.nome(), entidadeEnviada.getNome());
        assertEquals(dados.quantidade(), entidadeEnviada.getQuantidade());
        assertEquals(dados.valorUnitario(), entidadeEnviada.getValorUnitario());
        assertEquals(dados.dataValidade(), entidadeEnviada.getDataValidade());
        assertEquals(dados.dataFabricacao(), entidadeEnviada.getDataFabricacao());
        assertEquals(dados.nomeFabricante(), entidadeEnviada.getNomeFabricante());
    }

    @Test
    @DisplayName("Deve cadastrar vacina sem campos opcionais")
    void deveCadastrarVacinaSemCamposOpcionais() {
        DadosCadastroVacina dados = new DadosCadastroVacina("Febre Amarela", 0, new BigDecimal("10.00"), null, null, null);
        VacinaEntity vacinaSalva = new VacinaEntity(2L, "Febre Amarela", 0, new BigDecimal("10.00"), null, null, true, null);
        when(vacinaRepository.save(any(VacinaEntity.class))).thenReturn(vacinaSalva);

        ApiResponse<VacinaCreatedResponse> response = vacinaService.cadastrar(dados);

        assertEquals(HttpStatus.CREATED, response.status());
        assertEquals(2L, response.data().id());
        assertEquals("Febre Amarela", response.data().nome());
        assertEquals(0, response.data().quantidade());
        assertEquals(new BigDecimal("10.00"), response.data().valorUnitario());
        assertNull(response.data().dataValidade());
        assertNull(response.data().dataFabricacao());
        assertNull(response.data().nomeFabricante());
        verify(vacinaRepository, times(1)).save(any());
    }
}

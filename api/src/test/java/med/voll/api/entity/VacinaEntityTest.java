package med.voll.api.entity;

import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VacinaEntityTest {

    @Test
    void deveCriarVacinaComTodosOsArgumentosEValidarGetters() {
        VacinaEntity vacina = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), LocalDate.of(2027, 6, 15), LocalDate.of(2026, 1, 10), true, "Pfizer");

        assertEquals(1L, vacina.getId());
        assertEquals("BCG", vacina.getNome());
        assertEquals(100, vacina.getQuantidade());
        assertEquals(new BigDecimal("25.50"), vacina.getValorUnitario());
        assertEquals(LocalDate.of(2027, 6, 15), vacina.getDataValidade());
        assertEquals(LocalDate.of(2026, 1, 10), vacina.getDataFabricacao());
        assertEquals(true, vacina.getAtivo());
        assertEquals("Pfizer", vacina.getNomeFabricante());
    }

    @Test
    void deveSerIgualQuandoMesmoId() {
        VacinaEntity vacina1 = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), null, null, true, "Pfizer");
        VacinaEntity vacina2 = new VacinaEntity(1L, "Pfizer", 200, new BigDecimal("99.90"), null, null, true, "AstraZeneca");

        assertEquals(vacina1, vacina2);
        assertEquals(vacina1.hashCode(), vacina2.hashCode());
    }

    @Test
    void naoDeveSerIgualQuandoIdsDiferentes() {
        VacinaEntity vacina1 = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), null, null, true, "Pfizer");
        VacinaEntity vacina2 = new VacinaEntity(2L, "BCG", 100, new BigDecimal("25.50"), null, null, true, "Pfizer");

        assertNotEquals(vacina1, vacina2);
    }

    @Test
    void deveCriarVacinaComConstrutorSemArgumentos() {
        VacinaEntity vacina = new VacinaEntity();

        assertNull(vacina.getId());
        assertNull(vacina.getNome());
        assertNull(vacina.getQuantidade());
        assertNull(vacina.getValorUnitario());
        assertNull(vacina.getDataValidade());
        assertNull(vacina.getDataFabricacao());
        assertNull(vacina.getAtivo());
        assertNull(vacina.getNomeFabricante());
    }

    @Test
    void deveCriarVacinaAPartirDoDtoDeCadastroComAtivoTrue() {
        LocalDate dataValidade = LocalDate.of(2030, 3, 20);
        LocalDate dataFabricacao = LocalDate.of(2025, 8, 1);
        DadosCadastroVacina dados = new DadosCadastroVacina("Influenza", 30, new BigDecimal("45.90"), dataValidade, dataFabricacao, "Sanofi");

        VacinaEntity vacina = new VacinaEntity(dados);

        assertNull(vacina.getId());
        assertEquals(true, vacina.getAtivo());
        assertEquals("Influenza", vacina.getNome());
        assertEquals(30, vacina.getQuantidade());
        assertEquals(new BigDecimal("45.90"), vacina.getValorUnitario());
        assertEquals(dataValidade, vacina.getDataValidade());
        assertEquals(dataFabricacao, vacina.getDataFabricacao());
        assertEquals("Sanofi", vacina.getNomeFabricante());
    }

}

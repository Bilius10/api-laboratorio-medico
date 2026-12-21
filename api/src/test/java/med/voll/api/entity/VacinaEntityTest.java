package med.voll.api.entity;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class VacinaEntityTest {

    @Test
    void deveCriarVacinaComTodosOsArgumentosEValidarGetters() {
        VacinaEntity vacina = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), LocalDate.of(2027, 6, 15), LocalDate.of(2026, 1, 10), true);

        assertEquals(1L, vacina.getId());
        assertEquals("BCG", vacina.getNome());
        assertEquals(100, vacina.getQuantidade());
        assertEquals(new BigDecimal("25.50"), vacina.getValorUnitario());
        assertEquals(LocalDate.of(2027, 6, 15), vacina.getDataValidade());
        assertEquals(LocalDate.of(2026, 1, 10), vacina.getDataFabricacao());
        assertTrue(vacina.getAtivo());
    }

    @Test
    void deveCriarVacinaComAtivoFalse() {
        VacinaEntity vacina = new VacinaEntity(2L, "Pfizer", 50, new BigDecimal("99.90"), LocalDate.of(2027, 12, 31), LocalDate.of(2026, 6, 1), false);

        assertFalse(vacina.getAtivo());
    }

    @Test
    void deveCriarVacinaComAtivoNull() {
        VacinaEntity vacina = new VacinaEntity(3L, "CoronaVac", 200, new BigDecimal("45.00"), null, null, null);

        assertNull(vacina.getAtivo());
    }

    @Test
    void deveSerIgualQuandoMesmoId() {
        VacinaEntity vacina1 = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), null, null, true);
        VacinaEntity vacina2 = new VacinaEntity(1L, "Pfizer", 200, new BigDecimal("99.90"), null, null, false);

        assertEquals(vacina1, vacina2);
        assertEquals(vacina1.hashCode(), vacina2.hashCode());
    }

    @Test
    void naoDeveSerIgualQuandoIdsDiferentes() {
        VacinaEntity vacina1 = new VacinaEntity(1L, "BCG", 100, new BigDecimal("25.50"), null, null, true);
        VacinaEntity vacina2 = new VacinaEntity(2L, "BCG", 100, new BigDecimal("25.50"), null, null, true);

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
    }

}

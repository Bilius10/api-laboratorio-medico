package med.voll.api.dto.recebe.vacina;

import jakarta.validation.ConstraintViolation;
import jakarta.validation.Validation;
import jakarta.validation.Validator;
import jakarta.validation.ValidatorFactory;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DadosCadastroVacinaTest {

    private static ValidatorFactory validatorFactory;
    private static Validator validator;

    private static final String NOME = "BCG";
    private static final Integer QUANTIDADE = 100;
    private static final BigDecimal VALOR_UNITARIO = new BigDecimal("25.50");
    private static final String NOME_FABRICANTE = "Butantan";

    @BeforeAll
    static void setUp() {
        validatorFactory = Validation.buildDefaultValidatorFactory();
        validator = validatorFactory.getValidator();
    }

    @AfterAll
    static void tearDown() {
        validatorFactory.close();
    }

    private static LocalDate validadeValida() {
        return LocalDate.now().plusYears(1);
    }

    private static LocalDate fabricacaoValida() {
        return LocalDate.now().minusMonths(1);
    }

    private static DadosCadastroVacina dtoValido() {
        return new DadosCadastroVacina(NOME, QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);
    }

    private static Set<ConstraintViolation<DadosCadastroVacina>> validar(DadosCadastroVacina dto) {
        return validator.validate(dto);
    }

    private static boolean possuiViolacaoEm(Set<ConstraintViolation<DadosCadastroVacina>> violacoes, String campo) {
        return violacoes.stream().anyMatch(v -> v.getPropertyPath().toString().equals(campo));
    }

    @Test
    @DisplayName("Nao deve haver violacoes para DTO valido completo")
    void naoDeveHaverViolacoesParaDtoValidoCompleto() {
        assertTrue(validar(dtoValido()).isEmpty());
    }

    @Test
    @DisplayName("Nao deve haver violacoes para DTO valido somente com campos obrigatorios")
    void naoDeveHaverViolacoesParaDtoSomenteComObrigatorios() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, 0, VALOR_UNITARIO, null, null, null);

        assertTrue(validar(dto).isEmpty());
    }

    @Test
    @DisplayName("Deve haver violacao em nome quando estiver em branco")
    void deveHaverViolacaoQuandoNomeEmBranco() {
        DadosCadastroVacina dto = new DadosCadastroVacina("  ", QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        Set<ConstraintViolation<DadosCadastroVacina>> violacoes = validar(dto);

        assertTrue(possuiViolacaoEm(violacoes, "nome"));
        assertTrue(violacoes.stream()
                .anyMatch(v -> "{vacina.nome.notBlank}".equals(v.getMessageTemplate())));
    }

    @Test
    @DisplayName("Deve haver violacao em nome quando for nulo")
    void deveHaverViolacaoQuandoNomeNulo() {
        DadosCadastroVacina dto = new DadosCadastroVacina(null, QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "nome"));
    }

    @Test
    @DisplayName("Deve haver violacao em nome quando tiver mais de 100 caracteres")
    void deveHaverViolacaoQuandoNomeMaiorQue100() {
        DadosCadastroVacina dto = new DadosCadastroVacina("a".repeat(101), QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "nome"));
    }

    @Test
    @DisplayName("Nao deve haver violacao em nome com exatamente 100 caracteres")
    void naoDeveHaverViolacaoQuandoNomeCom100() {
        DadosCadastroVacina dto = new DadosCadastroVacina("a".repeat(100), QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertFalse(possuiViolacaoEm(validar(dto), "nome"));
    }

    @Test
    @DisplayName("Deve haver violacao em quantidade quando for nula")
    void deveHaverViolacaoQuandoQuantidadeNula() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, null, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "quantidade"));
    }

    @Test
    @DisplayName("Deve haver violacao em quantidade quando for negativa")
    void deveHaverViolacaoQuandoQuantidadeNegativa() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, -1, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "quantidade"));
    }

    @Test
    @DisplayName("Deve haver violacao em valorUnitario quando for nulo")
    void deveHaverViolacaoQuandoValorUnitarioNulo() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, null, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "valorUnitario"));
    }

    @Test
    @DisplayName("Deve haver violacao em valorUnitario quando for zero")
    void deveHaverViolacaoQuandoValorUnitarioZero() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, BigDecimal.ZERO, validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "valorUnitario"));
    }

    @Test
    @DisplayName("Deve haver violacao em valorUnitario quando tiver mais de 2 casas decimais")
    void deveHaverViolacaoQuandoValorUnitarioComTresCasasDecimais() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, new BigDecimal("10.123"), validadeValida(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "valorUnitario"));
    }

    @Test
    @DisplayName("Deve haver violacao em nomeFabricante quando tiver mais de 50 caracteres")
    void deveHaverViolacaoQuandoNomeFabricanteMaiorQue50() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, VALOR_UNITARIO, validadeValida(), fabricacaoValida(), "f".repeat(51));

        assertTrue(possuiViolacaoEm(validar(dto), "nomeFabricante"));
    }

    @Test
    @DisplayName("Deve haver violacao em dataFabricacao quando for futura")
    void deveHaverViolacaoQuandoDataFabricacaoFutura() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, VALOR_UNITARIO, validadeValida(), LocalDate.now().plusDays(1), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "dataFabricacao"));
    }

    @Test
    @DisplayName("Deve haver violacao em dataValidade quando for hoje")
    void deveHaverViolacaoQuandoDataValidadeHoje() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, VALOR_UNITARIO, LocalDate.now(), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "dataValidade"));
    }

    @Test
    @DisplayName("Deve haver violacao em dataValidade quando for passada")
    void deveHaverViolacaoQuandoDataValidadePassada() {
        DadosCadastroVacina dto = new DadosCadastroVacina(NOME, QUANTIDADE, VALOR_UNITARIO, LocalDate.now().minusDays(1), fabricacaoValida(), NOME_FABRICANTE);

        assertTrue(possuiViolacaoEm(validar(dto), "dataValidade"));
    }
}

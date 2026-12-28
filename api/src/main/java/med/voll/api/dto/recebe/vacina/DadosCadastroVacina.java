package med.voll.api.dto.recebe.vacina;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosCadastroVacina(
        @NotBlank(message = "{vacina.nome.notBlank}")
        @Size(max = 100, message = "{vacina.nome.size}") String nome,

        @NotNull(message = "{vacina.quantidade.notNull}")
        @PositiveOrZero(message = "{vacina.quantidade.positiveOrZero}") Integer quantidade,

        @NotNull(message = "{vacina.valorUnitario.notNull}")
        @Positive(message = "{vacina.valorUnitario.positive}")
        @Digits(integer = 8, fraction = 2, message = "{vacina.valorUnitario.digits}") BigDecimal valorUnitario,

        @Future(message = "{vacina.dataValidade.future}") LocalDate dataValidade,

        @PastOrPresent(message = "{vacina.dataFabricacao.pastOrPresent}") LocalDate dataFabricacao,

        @Size(max = 50, message = "{vacina.nomeFabricante.size}") String nomeFabricante
) {}

package med.voll.api.dto.recebe.vacina;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;
import java.time.LocalDate;

public record DadosCadastroVacina(
        @NotBlank(message = "O nome da vacina e obrigatorio")
        @Size(max = 100, message = "O nome deve ter no maximo 100 caracteres") String nome,

        @NotNull(message = "A quantidade e obrigatoria")
        @PositiveOrZero(message = "A quantidade nao pode ser negativa") Integer quantidade,

        @NotNull(message = "O valor unitario e obrigatorio")
        @DecimalMin(value = "0.00", inclusive = true, message = "O valor unitario nao pode ser negativo")
        @Digits(integer = 8, fraction = 2, message = "O valor unitario deve ter ate 8 digitos inteiros e 2 decimais") BigDecimal valorUnitario,

        LocalDate dataValidade,

        LocalDate dataFabricacao,

        @Size(max = 50, message = "O nome do fabricante deve ter no maximo 50 caracteres") String nomeFabricante
) {}

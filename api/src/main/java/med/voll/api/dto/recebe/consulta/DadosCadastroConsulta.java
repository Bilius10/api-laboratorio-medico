package med.voll.api.dto.recebe.consulta;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import org.hibernate.validator.constraints.br.CPF;

import java.time.LocalDateTime;

public record DadosCadastroConsulta(
        @NotBlank(message = "{consulta.crm.notBlank}")
        @Pattern(regexp = "\\d{4,6}", message = "{consulta.crm.pattern}") String crm,

        @NotBlank(message = "{consulta.cpf.notBlank}")
        @CPF(message = "{consulta.cpf.invalid}") String cpf,

        @NotNull(message = "{consulta.data.notNull}")
        @Future(message = "{consulta.data.future}") LocalDateTime data
) {}

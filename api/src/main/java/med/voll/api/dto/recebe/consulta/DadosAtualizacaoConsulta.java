package med.voll.api.dto.recebe.consulta;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DadosAtualizacaoConsulta(
        @NotNull(message = "{consulta.id.notNull}") Long id,

        @Future(message = "{consulta.data.future}") LocalDateTime data,

        Boolean ativo
) {}

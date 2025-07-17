package med.voll.api.dto.devolve.consulta;

import java.time.LocalDateTime;

public record ConsultaUpdateResponse(Long id,
                                     LocalDateTime data_consulta,
                                     Boolean ativo) {
}

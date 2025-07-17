package med.voll.api.dto.devolve.consulta;

import java.time.LocalDateTime;

public record ConsultaListResponse(Long id,
                                   Long nome_medico,
                                   Long nome_paciente,
                                   LocalDateTime data_consulta) {
}

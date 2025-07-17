package med.voll.api.dto.devolve.consulta;

import java.time.LocalDateTime;

public record ConsultaCreatedResponse(String nome_medico,
                                      String nome_paciente,
                                      LocalDateTime data_consulta) {
}

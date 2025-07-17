package med.voll.api.dto.devolve.medico;

import med.voll.api.enums.Especialidade;

public record MedicoListResponse(Long id,
                                 String nome,
                                 String email,
                                 String telefone,
                                 Especialidade especialidade,
                                 String crm) {
}

package med.voll.api.dto.devolve.medico;

public record MedicoUpdateResponse(Long id,
                                   String nome,
                                   String email,
                                   String telefone) {
}

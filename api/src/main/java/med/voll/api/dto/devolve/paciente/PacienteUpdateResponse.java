package med.voll.api.dto.devolve.paciente;

public record PacienteUpdateResponse(Long id,
                                     String nome,
                                     String email,
                                     String telefone) {
}

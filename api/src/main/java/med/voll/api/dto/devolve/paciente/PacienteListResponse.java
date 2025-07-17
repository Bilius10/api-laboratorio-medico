package med.voll.api.dto.devolve.paciente;

public record PacienteListResponse(Long id,
                                   String nome,
                                   String email,
                                   String telefone,
                                   String cpf) {
}

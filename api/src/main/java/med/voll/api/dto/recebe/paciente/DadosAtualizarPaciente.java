package med.voll.api.dto.recebe.paciente;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import med.voll.api.dto.recebe.DadosEndereco;

public record DadosAtualizarPaciente(
        @NotNull(message = "{paciente.id.notNull}") Long id,

        @Size(max = 100, message = "{paciente.nome.size}") String nome,

        @Email(message = "{paciente.email.invalid}")
        @Size(max = 100, message = "{paciente.email.size}") String email,

        @Pattern(regexp = "\\d{13}", message = "{paciente.telefone.pattern}") String telefone,

        Boolean ativo,
        DadosEndereco endereco
) {}

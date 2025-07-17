package med.voll.api.dto.recebe.paciente;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import med.voll.api.dto.recebe.DadosEndereco;
import org.hibernate.validator.constraints.br.CPF;

public record DadosCadastroPaciente(
        @NotBlank(message = "{paciente.nome.notBlank}")
        @Size(max = 100, message = "{paciente.nome.size}") String nome,

        @NotBlank(message = "{paciente.email.notBlank}")
        @Email(message = "{paciente.email.invalid}")
        @Size(max = 100, message = "{paciente.email.size}") String email,

        @NotBlank(message = "{paciente.telefone.notBlank}")
        @Pattern(regexp = "\\d{13}", message = "{paciente.telefone.pattern}") String telefone,

        @NotBlank(message = "{paciente.cpf.notBlank}")
        @CPF(message = "{paciente.cpf.invalid}") String cpf,

        @NotNull(message = "{paciente.endereco.notNull}")
        @Valid DadosEndereco endereco
) {}


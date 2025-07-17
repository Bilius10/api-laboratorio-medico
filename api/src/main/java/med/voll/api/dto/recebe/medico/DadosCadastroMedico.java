package med.voll.api.dto.recebe.medico;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import med.voll.api.dto.recebe.DadosEndereco;

public record DadosCadastroMedico(
        @NotBlank(message = "{medico.nome.notBlank}")
        @Size(max = 100, message = "{medico.nome.size}") String nome,

        @NotBlank(message = "{medico.email.notBlank}")
        @Email(message = "{medico.email.invalid}")
        @Size(max = 100, message = "{medico.email.size}") String email,

        @NotBlank(message = "{medico.crm.notBlank}")
        @Pattern(regexp = "\\d{4,6}", message = "{medico.crm.pattern}") String crm,

        @NotBlank(message = "{medico.telefone.notBlank}")
        @Pattern(regexp = "\\d{13}", message = "{medico.telefone.pattern}") String telefone,

        @NotBlank(message = "{medico.especialidade.notBlank}") String especialidade,

        @NotNull(message = "{medico.endereco.notNull}")
        @Valid DadosEndereco endereco
) {}


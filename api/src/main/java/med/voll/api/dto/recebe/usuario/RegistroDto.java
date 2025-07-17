package med.voll.api.dto.recebe.usuario;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegistroDto(
        @NotBlank(message = "{login.notBlank}")
        @Size(max = 100, message = "{login.size}") String login,

        @NotBlank(message = "{senha.notBlank}")
        @Size(max = 255, message = "{senha.size}") String senha
) {}
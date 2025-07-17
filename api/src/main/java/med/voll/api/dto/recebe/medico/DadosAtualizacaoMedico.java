package med.voll.api.dto.recebe.medico;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import med.voll.api.dto.recebe.DadosEndereco;

public record DadosAtualizacaoMedico(
        @NotNull(message = "{medico.id.notNull}") Long id,

        @Size(max = 100, message = "{medico.nome.size}") String nome,

        String telefone,
        Boolean ativo,
        DadosEndereco endereco
) {}
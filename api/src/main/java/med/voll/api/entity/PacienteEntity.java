package med.voll.api.entity;

import jakarta.persistence.*;
import lombok.*;
import med.voll.api.dto.recebe.paciente.DadosAtualizarPaciente;
import med.voll.api.dto.recebe.paciente.DadosCadastroPaciente;

@Table(name = "Pacientes")
@Entity(name = "Paciente")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class PacienteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String telefone;
    private String cpf;

    @Embedded
    private Endereco endereco;

    private Boolean ativo;

    public PacienteEntity(DadosCadastroPaciente dados){
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.telefone = dados.telefone();
        this.cpf = dados.cpf();
        this.endereco = new Endereco(dados.endereco());
    }

    public void atualizarPaciente(DadosAtualizarPaciente dados){
        if(dados.nome() != null){
            this.nome = dados.nome();
        }

        if(dados.email() != null){
            this.email = dados.email();
        }

        if(dados.telefone() != null){
            this.telefone = dados.telefone();
        }

        if(dados.endereco() != null){
            this.endereco.atualiarEndereco(dados.endereco());
        }

        if(dados.ativo() != null){
            this.ativo = dados.ativo();
        }
    }

}

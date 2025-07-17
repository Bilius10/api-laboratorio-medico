package med.voll.api.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import med.voll.api.dto.recebe.medico.DadosAtualizacaoMedico;
import med.voll.api.dto.recebe.medico.DadosCadastroMedico;
import med.voll.api.enums.Especialidade;


@Table(name = "medicos")
@Entity(name = "medico")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class MedicoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String email;
    private String crm;
    private String telefone;

    @Enumerated(EnumType.STRING)
    private Especialidade especialidade;

    @Embedded
    private Endereco endereco;

    private Boolean ativo;

    public MedicoEntity(DadosCadastroMedico dados){
        this.ativo = true;
        this.nome = dados.nome();
        this.email = dados.email();
        this.crm = dados.crm();
        this.telefone = dados.telefone();
        this.especialidade = Especialidade.valueOf(dados.especialidade().toUpperCase());
        this.endereco = new Endereco(dados.endereco());
    }
    public void atualizarMedico(DadosAtualizacaoMedico dados){
        this.id = dados.id();

        if(dados.nome() != null){
            this.nome = dados.nome();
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

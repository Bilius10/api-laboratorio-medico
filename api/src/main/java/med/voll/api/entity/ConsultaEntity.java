package med.voll.api.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.*;
import med.voll.api.dto.recebe.consulta.DadosAtualizacaoConsulta;

import java.time.LocalDateTime;

@Table(name = "Consultas")
@Entity(name = "Consulta")
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class ConsultaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "medico_id", nullable = false)
    @JsonIgnore
    private MedicoEntity medico;

    @ManyToOne
    @JoinColumn(name = "pacientes_id", nullable = false)
    @JsonIgnore
    private PacienteEntity paciente;

    @Column(name = "data_consulta")
    private LocalDateTime dataConsulta;
    private Boolean ativo;

    public ConsultaEntity(MedicoEntity medico, PacienteEntity paciente, LocalDateTime dataConsulta){
        this.ativo = true;
        this.medico = medico;
        this.paciente = paciente;
        this.dataConsulta = dataConsulta;
    }

    public void atualizarConsulta(DadosAtualizacaoConsulta dados){
        if(dados.data() != null){
            this.dataConsulta = dados.data();
        }

        if(dados.ativo() != null){
            this.ativo = dados.ativo();
        }
    }
}

package med.voll.api.entity;

import jakarta.persistence.*;
import lombok.*;
import med.voll.api.dto.recebe.vacina.DadosCadastroVacina;

import java.math.BigDecimal;
import java.time.LocalDate;

@Table(name = "Vacinas")
@Entity(name = "Vacina")
@Getter
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(of = "id")
public class VacinaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private Integer quantidade;

    @Column(name = "valor_unitario")
    private BigDecimal valorUnitario;

    @Column(name = "data_validade", nullable = true)
    private LocalDate dataValidade;

    @Column(name = "data_fabricacao", nullable = true)
    private LocalDate dataFabricacao;

    private Boolean ativo;

    @Column(name = "nome_fabricante", length = 50)
    private String nomeFabricante;

    public VacinaEntity(DadosCadastroVacina dados) {
        this.ativo = true;
        this.nome = dados.nome();
        this.quantidade = dados.quantidade();
        this.valorUnitario = dados.valorUnitario();
        this.dataValidade = dados.dataValidade();
        this.dataFabricacao = dados.dataFabricacao();
        this.nomeFabricante = dados.nomeFabricante();
    }

}

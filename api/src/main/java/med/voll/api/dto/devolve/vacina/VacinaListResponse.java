package med.voll.api.dto.devolve.vacina;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VacinaListResponse(Long id,
                                 String nome,
                                 Integer quantidade,
                                 BigDecimal valorUnitario,
                                 LocalDate dataValidade,
                                 LocalDate dataFabricacao,
                                 Boolean ativo,
                                 String nomeFabricante) {
}

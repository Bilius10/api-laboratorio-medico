package med.voll.api.dto.devolve.vacina;

import java.math.BigDecimal;
import java.time.LocalDate;

public record VacinaCreatedResponse(Long id,
                                    String nome,
                                    Integer quantidade,
                                    BigDecimal valorUnitario,
                                    LocalDate dataValidade,
                                    LocalDate dataFabricacao,
                                    String nomeFabricante) {
}

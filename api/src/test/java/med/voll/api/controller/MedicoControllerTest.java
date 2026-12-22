package med.voll.api.controller;

import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import med.voll.api.repository.MedicoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithAnonymousUser;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsInAnyOrder;
import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@WithMockUser(roles = "VISITANTE")
class MedicoControllerTest {

    private static final String ROTA = "/medicos/especialidade/{especialidade}";

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private MedicoRepository medicoRepository;

    @BeforeEach
    void setUp() {
        medicoRepository.deleteAll();
        medicoRepository.saveAll(List.of(
                novoMedico("Ana Cardio", "ana.cardio@voll.med", "200001", "11988880001", Especialidade.CARDIOLOGIA, true),
                novoMedico("Bruno Cardio", "bruno.cardio@voll.med", "200002", "11988880002", Especialidade.CARDIOLOGIA, true),
                novoMedico("Carla Inativa", "carla.inativa@voll.med", "200003", "11988880003", Especialidade.CARDIOLOGIA, false),
                novoMedico("Diego Orto", "diego.orto@voll.med", "200004", "11988880004", Especialidade.ORTOPEDIA, true)
        ));
    }

    @ParameterizedTest
    @ValueSource(strings = {"cardiologia", "CARDIOLOGIA", "Cardiologia"})
    @DisplayName("Deve listar apenas medicos ativos da especialidade, ignorando caixa, so com nome/email/telefone")
    void deveListarMedicosAtivosDaEspecialidadeIgnorandoCaixa(String especialidade) throws Exception {
        mockMvc.perform(get(ROTA, especialidade))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", hasSize(2)))
                .andExpect(jsonPath("$.data[*].nome", containsInAnyOrder("Ana Cardio", "Bruno Cardio")))
                .andExpect(jsonPath("$.data[*].email", containsInAnyOrder("ana.cardio@voll.med", "bruno.cardio@voll.med")))
                .andExpect(jsonPath("$.data[*].telefone", containsInAnyOrder("11988880001", "11988880002")))
                .andExpect(jsonPath("$.data[0].nome").isNotEmpty())
                .andExpect(jsonPath("$.data[0].email").isNotEmpty())
                .andExpect(jsonPath("$.data[0].telefone").isNotEmpty())
                .andExpect(jsonPath("$.data[0].id").doesNotExist())
                .andExpect(jsonPath("$.data[0].crm").doesNotExist())
                .andExpect(jsonPath("$.data[0].especialidade").doesNotExist())
                .andExpect(jsonPath("$.data[0].endereco").doesNotExist())
                .andExpect(jsonPath("$.data[0].ativo").doesNotExist());
    }

    @Test
    @DisplayName("Deve retornar 200 com lista vazia para especialidade valida sem medicos")
    void deveRetornarListaVaziaParaEspecialidadeSemMedicos() throws Exception {
        mockMvc.perform(get(ROTA, "ginecologia"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data", hasSize(0)));
    }

    @Test
    @DisplayName("Deve retornar 400 para especialidade inexistente")
    void deveRetornar400ParaEspecialidadeInvalida() throws Exception {
        mockMvc.perform(get(ROTA, "pediatria"))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Especialidade invalida"));
    }

    @Test
    @WithAnonymousUser
    @DisplayName("Deve negar acesso sem usuario autenticado")
    void deveNegarAcessoSemAutenticacao() throws Exception {
        mockMvc.perform(get(ROTA, "cardiologia"))
                .andExpect(status().is4xxClientError());
    }

    private MedicoEntity novoMedico(String nome, String email, String crm, String telefone,
                                    Especialidade especialidade, boolean ativo) {
        return new MedicoEntity(null, nome, email, crm, telefone, especialidade, null, ativo);
    }
}

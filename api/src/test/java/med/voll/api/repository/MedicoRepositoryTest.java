package med.voll.api.repository;

import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class MedicoRepositoryTest {

    @Autowired
    private MedicoRepository medicoRepository;

    @Autowired
    private TestEntityManager entityManager;

    @BeforeEach
    void setUp() {
        persistirMedico("Ana Cardio", "ana.cardio@voll.med", "100001", "11999990001", Especialidade.CARDIOLOGIA, true);
        persistirMedico("Bruno Cardio", "bruno.cardio@voll.med", "100002", "11999990002", Especialidade.CARDIOLOGIA, true);
        persistirMedico("Carla Inativa", "carla.inativa@voll.med", "100003", "11999990003", Especialidade.CARDIOLOGIA, false);
        persistirMedico("Diego Orto", "diego.orto@voll.med", "100004", "11999990004", Especialidade.ORTOPEDIA, true);
        entityManager.flush();
        entityManager.clear();
    }

    @Test
    @DisplayName("Deve retornar apenas os medicos ativos da especialidade informada")
    void deveRetornarApenasMedicosAtivosDaEspecialidade() {
        List<MedicoEntity> resultado = medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.CARDIOLOGIA);

        assertThat(resultado)
                .extracting(MedicoEntity::getNome)
                .containsExactlyInAnyOrder("Ana Cardio", "Bruno Cardio");
    }

    @Test
    @DisplayName("Deve retornar lista vazia para especialidade valida sem medicos")
    void deveRetornarListaVaziaParaEspecialidadeSemMedicos() {
        List<MedicoEntity> resultado = medicoRepository.findAllByEspecialidadeAndAtivoTrue(Especialidade.GINECOLOGIA);

        assertThat(resultado).isEmpty();
    }

    private void persistirMedico(String nome, String email, String crm, String telefone,
                                 Especialidade especialidade, boolean ativo) {
        entityManager.persist(new MedicoEntity(null, nome, email, crm, telefone, especialidade, null, ativo));
    }
}

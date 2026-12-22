package med.voll.api.repository;

import med.voll.api.entity.MedicoEntity;
import med.voll.api.enums.Especialidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MedicoRepository extends JpaRepository<MedicoEntity, Long> {

    List<MedicoEntity> findAllByAtivoTrue();

    Optional<MedicoEntity> findByCrmAndAtivoTrue(String crm);

    List<MedicoEntity> findAllByEspecialidadeAndAtivoTrue(Especialidade especialidade);
}

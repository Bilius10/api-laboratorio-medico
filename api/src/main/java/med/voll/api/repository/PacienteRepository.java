package med.voll.api.repository;

import med.voll.api.entity.PacienteEntity;
import org.aspectj.weaver.Lint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PacienteRepository extends JpaRepository<PacienteEntity, Long> {

    List<PacienteEntity> findAllByAtivoTrue();

    Optional<PacienteEntity> findByCpfAndAtivoTrue(String cpf);
}

package med.voll.api.repository;

import med.voll.api.entity.ConsultaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ConsultaRepository extends JpaRepository<ConsultaEntity, Long> {

    List<ConsultaEntity> findAllByDataConsultaAndMedico_IdAndAtivoTrue(LocalDateTime data_consulta, Long medico_id);

    List<ConsultaEntity> findAllByDataConsultaBetweenAndPaciente_IdAndAtivoTrue(LocalDateTime inicio, LocalDateTime fim, Long pacienteId);




}

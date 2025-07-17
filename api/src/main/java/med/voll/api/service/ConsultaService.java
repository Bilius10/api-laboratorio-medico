package med.voll.api.service;

import med.voll.api.dto.devolve.ApiResponse;
import med.voll.api.dto.devolve.consulta.ConsultaCreatedResponse;
import med.voll.api.dto.devolve.consulta.ConsultaListResponse;
import med.voll.api.dto.devolve.consulta.ConsultaUpdateResponse;
import med.voll.api.dto.recebe.consulta.DadosAtualizacaoConsulta;
import med.voll.api.dto.recebe.consulta.DadosCadastroConsulta;
import med.voll.api.entity.ConsultaEntity;
import med.voll.api.entity.MedicoEntity;
import med.voll.api.entity.PacienteEntity;
import med.voll.api.exception.consulta.*;
import med.voll.api.exception.medico.MedicoNotFoundException;
import med.voll.api.exception.paciente.PacienteNotFoundException;
import med.voll.api.repository.ConsultaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import java.time.*;
import java.util.List;

@Service
public class ConsultaService {

    @Autowired
    private ConsultaRepository consultaRepository;
    @Autowired
    private MedicoService medicoService;
    @Autowired
    private PacienteService pacienteService;

    public ApiResponse<ConsultaCreatedResponse> agendarConsulta(DadosCadastroConsulta dadosCadastroConsulta){

        PacienteEntity pacienteEntity = procurarPacientePorCpf(dadosCadastroConsulta.cpf());

        MedicoEntity medicoEntity = procurarMedicoPorCrm(dadosCadastroConsulta.crm());

        ConsultaEntity consultaEntity = new ConsultaEntity(medicoEntity, pacienteEntity, dadosCadastroConsulta.data());

        validarConsulta(consultaEntity);

        consultaRepository.save(consultaEntity);

        ConsultaCreatedResponse consultaCreatedResponse = new ConsultaCreatedResponse(consultaEntity.getMedico().getNome(),
                consultaEntity.getPaciente().getNome(),
                dadosCadastroConsulta.data());

        return new ApiResponse<>(HttpStatus.OK, "Consulta agendada com sucesso", consultaCreatedResponse);

    }

    private void validarConsulta(ConsultaEntity consulta){
        verifcarSeClinicaEstaAberta(consulta.getDataConsulta());

        verificarSeConsultaTerminaAntesDoFechamento(consulta.getDataConsulta());

        verificarAntecedenciaDaConsulta(consulta.getDataConsulta());

        verificarSeMedicoJaPossuemConsultaAgendaParaODia(consulta.getDataConsulta(), consulta.getMedico().getId());

        verificarSePacienteJaPossuiConsultaNesseDia(consulta.getDataConsulta().toLocalDate(), consulta.getPaciente().getId());
    }

    private void verificarSeConsultaTerminaAntesDoFechamento(LocalDateTime data) {
        LocalTime horaFechamento = LocalTime.of(19, 0); // 19:00
        LocalDateTime fimConsulta = data.plusHours(1);

        if (fimConsulta.toLocalTime().isAfter(horaFechamento)) {
            throw new ConsultaForaDoHorarioPermitidoException("Consulta termina após o horário de funcionamento da clínica (19h)");
        }
    }

    private void verificarSePacienteJaPossuiConsultaNesseDia(LocalDate data, Long idPaciente){
        LocalDateTime inicioDoDia = data.atStartOfDay();
        LocalDateTime fimDoDia = data.atTime(23, 59, 59);

        List<ConsultaEntity> consultas = consultaRepository.
                findAllByDataConsultaBetweenAndPaciente_IdAndAtivoTrue(inicioDoDia, fimDoDia, idPaciente);

        if(!consultas.isEmpty()){
            throw new PacienteJaPossuiConsultaNoDiaException("Paciente ja possui consulta nesse dia");
        }
    }

    private void verifcarSeClinicaEstaAberta(LocalDateTime data){
        if((data.getDayOfWeek() == DayOfWeek.SUNDAY) || (data.getHour() < 7) || (data.getHour() > 19)){
            throw new ClinicaIsClosedException("Clinica esta fechada no dia do agendamento");
        }
    }

    private void verificarAntecedenciaDaConsulta(LocalDateTime data){
        Duration diferenca = Duration.between(LocalDateTime.now(), data);

        if (!diferenca.isNegative() && diferenca.toMinutes() < 30) {
            throw new AntecendenciaMenorQue30MinutosException("Necessario mais de 30 minutos de antecedencia para marcar uma consulta");
        }
    }

    private MedicoEntity procurarMedicoPorCrm(String crm){

        return medicoService.procurarMedicoPorCrm(crm)
                .orElseThrow(() -> new MedicoNotFoundException("CRM não está vinculado a nenhum médico, ou medico esta inativo"));
    }

    private PacienteEntity procurarPacientePorCpf(String cpf){

        return pacienteService.procurarPacientePorCpf(cpf)
                .orElseThrow(() -> new PacienteNotFoundException("Cpf não esta vinculado a nenhum paciente, ou paciente esta inativo"));
    }

    private void verificarSeMedicoJaPossuemConsultaAgendaParaODia(LocalDateTime data_consulta, Long medico_id){
        List<ConsultaEntity> allBydataConsultaAndmedicoId =
                consultaRepository.findAllByDataConsultaAndMedico_IdAndAtivoTrue(data_consulta, medico_id);

        if(!allBydataConsultaAndmedicoId.isEmpty()){
            throw new MedicoHasConsultaException("Medico ja possui consulta nessa data");
        }

    }

    public ApiResponse<List<ConsultaListResponse>> listar(){
        List<ConsultaEntity> lista = consultaRepository.findAll();

        List<ConsultaListResponse> consultaListResponses = lista.stream().map(consulta -> new ConsultaListResponse(
                        consulta.getId(),
                        consulta.getMedico().getId(),
                        consulta.getPaciente().getId(),
                        consulta.getDataConsulta()
                ))
                .toList();

        return new ApiResponse<>(HttpStatus.OK, "Lista das consulta", consultaListResponses);
    }

    public ApiResponse<ConsultaUpdateResponse> atualizar(DadosAtualizacaoConsulta dadosAtualizacaoConsulta) {
        ConsultaEntity consulta = consultaRepository.findById(dadosAtualizacaoConsulta.id())
                .orElseThrow(() -> new ConsultaNotFoundException("Consulta não encontrada"));

        if (dadosAtualizacaoConsulta.data() != null &&
                !dadosAtualizacaoConsulta.data().isEqual(consulta.getDataConsulta())) {

            validarAtualizacaoDeConsulta(dadosAtualizacaoConsulta, consulta);
        }


        consulta.atualizarConsulta(dadosAtualizacaoConsulta);
        consultaRepository.save(consulta);

        ConsultaUpdateResponse consultaUpdateResponse = new ConsultaUpdateResponse(
                consulta.getId(),
                consulta.getDataConsulta(),
                consulta.getAtivo());

        return new ApiResponse<>(HttpStatus.OK, "Consulta atualizada com sucesso", consultaUpdateResponse);
    }

    private void validarAtualizacaoDeConsulta(DadosAtualizacaoConsulta dados, ConsultaEntity consulta) {
        LocalDateTime novaData = dados.data();

        verifcarSeClinicaEstaAberta(novaData);

        verificarSeConsultaTerminaAntesDoFechamento(novaData);

        verificarAntecedenciaDaConsulta(novaData);

        verificarSeMedicoJaPossuemConsultaAgendaParaODia(novaData, consulta.getMedico().getId());

        verificarSePacienteJaPossuiConsultaNesseDia(novaData.toLocalDate(), consulta.getPaciente().getId());
    }


    public ApiResponse<LocalDateTime> deletar(Long id){
        ConsultaEntity consulta = consultaRepository.findById(id)
                .orElseThrow(() -> new ConsultaNotFoundException("Consulta não encontrada"));

        consultaRepository.delete(consulta);
        return new ApiResponse<>(HttpStatus.NO_CONTENT, "Consulta deletada com sucesso", consulta.getDataConsulta());
    }
}

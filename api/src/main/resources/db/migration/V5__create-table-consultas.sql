CREATE TABLE consultas(

    id Serial not null,
    medico_id BigInt not null,
    pacientes_id BigInt not null,
    data_consulta TIMESTAMP not null,

    primary key(id),
    foreign key(medico_id) references medicos(id),
    foreign key(pacientes_id) references pacientes(id)
)
create table pacientes(
    id Serial not null,
    nome varchar(100) not null,
    email varchar(100) not null,
    cpf varchar(14) not null,
    logradouro varchar(100) not null,
    bairro varchar(100) not null,
    cep varchar(9) not null,
    complemento varchar(100),
    numero varchar(20),
    uf char(2) not null,
    cidade varchar(100) not null,
    telefone varchar(20) not null,
    ativo boolean not null,

    primary key(id)
)
create table vacinas(
    id Serial not null,
    nome varchar(100) not null,
    quantidade integer not null,
    valor_unitario numeric(10,2) not null,

    primary key(id)
)
create database Xadrez_Escolar;

use Xadrez_Escolar;

create table PartidaTorneio (
    ID_PARTIDA bigint identity(1,1) primary key,
    NR_MESA int not null,
    TX_JOGADOR_BRANCAS varchar(100) not null,
    TX_JOGADOR_PRETAS varchar(100) not null,
    TX_VENCEDOR varchar(20) not null default 'PENDENTE',
    NR_TEMPO_GASTO_MINUTOS int null,
    CHK_FINALIZADA bit not null default 0
);
create table if not exists USERS (
    ID bigint auto_increment primary key,
    NAME varchar(255) unique
);
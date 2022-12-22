create sequence sequence_generator
    increment by 50;

alter sequence sequence_generator owner to postgres;

create table databasechangeloglock
(
    id          integer not null
        primary key,
    locked      boolean not null,
    lockgranted timestamp,
    lockedby    varchar(255)
);

alter table databasechangeloglock
    owner to postgres;

create table databasechangelog
(
    id            varchar(255) not null,
    author        varchar(255) not null,
    filename      varchar(255) not null,
    dateexecuted  timestamp    not null,
    orderexecuted integer      not null,
    exectype      varchar(10)  not null,
    md5sum        varchar(35),
    description   varchar(255),
    comments      varchar(255),
    tag           varchar(255),
    liquibase     varchar(20),
    contexts      varchar(255),
    labels        varchar(255),
    deployment_id varchar(10)
);

alter table databasechangelog
    owner to postgres;

create table jhi_user
(
    id                 bigint      not null
        primary key,
    login              varchar(50) not null
        constraint ux_user_login
            unique,
    password_hash      varchar(60) not null,
    first_name         varchar(50),
    last_name          varchar(50),
    email              varchar(191)
        constraint ux_user_email
            unique,
    image_url          varchar(256),
    activated          boolean     not null,
    lang_key           varchar(10),
    activation_key     varchar(20),
    reset_key          varchar(20),
    created_by         varchar(50) not null,
    created_date       timestamp,
    reset_date         timestamp,
    last_modified_by   varchar(50),
    last_modified_date timestamp
);

alter table jhi_user
    owner to postgres;

create table jhi_authority
(
    name varchar(50) not null
        primary key
);

alter table jhi_authority
    owner to postgres;

create table jhi_user_authority
(
    user_id        bigint      not null
        constraint fk_user_id
            references jhi_user,
    authority_name varchar(50) not null
        constraint fk_authority_name
            references jhi_authority,
    primary key (user_id, authority_name)
);

alter table jhi_user_authority
    owner to postgres;


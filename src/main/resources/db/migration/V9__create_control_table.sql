create table control
(
    id text default gen_random_uuid() not null
        constraint control_pk
            primary key,
    active_year smallint not null
);
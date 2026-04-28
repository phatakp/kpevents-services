create table donations
(
    id text default gen_random_uuid() not null
        constraint donations_pk
            primary key,
    txn_id           text                  not null
        constraint donations_txn_id_fk_1
            references transactions(id),
    donor_name  text                        not null,
    building   varchar(1)                   not null,
    flat       smallint                     not null,
    quantity   smallint default 0

);

alter table donations
    add constraint check_donations_building
        check (donations.building in ('A', 'B', 'C', 'D', 'E', 'F', 'G'));

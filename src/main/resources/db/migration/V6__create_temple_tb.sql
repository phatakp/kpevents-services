create table temple_items
(
    id        bigint generated always as identity
        constraint temple_pk
            primary key,
    item_name text   not null
        constraint temple_pk_2
            unique,
    quantity  float4 default 0,
    amount    float4 not null
);

create table temple_bookings
(
    id           text default gen_random_uuid() not null
        constraint temple_bookings_pk
            primary key,
    item_id      bigint     not null
        constraint temple_bookings_item_fk
            references temple_items (id),
    txn_id       text                    not null
        constraint temple_bookings_txn_id_fk_2
            references transactions (id),
    booking_name text       not null,
    building     varchar(1) not null,
    flat         smallint   not null,
    quantity     float4 default 0,
    amount       float4     not null,
    is_confirmed   boolean   default false not null,
    created_at   timestamp  default now()  not null,
    constraint temple_bookings_pk_2
        unique (item_id, txn_id)
);

alter table temple_bookings
    add constraint check_booking_amt
        check (temple_bookings.amount > 0),
    add constraint check_temple_building
        check (temple_bookings.building in ('A', 'B', 'C', 'D', 'E', 'F', 'G'));
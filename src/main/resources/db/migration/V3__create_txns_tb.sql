create table transactions
(
    id text default gen_random_uuid() not null
        constraint transactions_pk
            primary key,
    description  text                    ,
    amount       float4                  not null,
    date        date default CURRENT_DATE not null,
    committee    varchar(20)             not null ,
    year         smallint                not null,
    txn_user_id   varchar(64)            not null
        constraint transactions_users_fk_1
            references users (clerk_id),
    txn_type       varchar(20) default 'DONATION' not null,
    txn_sub_type   varchar(20),
    txn_mode       varchar(20) default 'ONLINE' not null,
    log_user_id   varchar(64)            not null
        constraint transactions_users_fk_2
            references users (clerk_id),
    created_at     timestamp default now() not null
);

alter table transactions
    add constraint check_committee
        check (transactions.committee in ('CULTURAL', 'TEMPLE')),
    add constraint check_txn_sub_type
        check (transactions.txn_sub_type in ('ANNADAAN','ADDITIONAL','EXTERNAL',null)),
    add constraint check_txn_type
        check (transactions.txn_type in ('DONATION', 'EXPENSE','TRANSFER')),
    add constraint check_txn_mode
        check (transactions.txn_mode in ('CASH', 'ONLINE')),
    add constraint check_year
        check (transactions.year >=2025);
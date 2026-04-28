alter table transactions
    add trf_id text default gen_random_uuid();
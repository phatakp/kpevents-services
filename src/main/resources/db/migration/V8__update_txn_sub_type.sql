alter table transactions
    drop constraint check_txn_sub_type;

alter table transactions
    add constraint check_txn_sub_type
        check (transactions.txn_sub_type in ('ANNADAAN','ADDITIONAL','EXTERNAL','ITEMIZED',null));
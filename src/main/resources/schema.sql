create table prices (
                        id          bigint         primary key,
                        brand_id    bigint         not null,
                        product_id  bigint         not null,
                        price_list  bigint         not null,
                        start_date  timestamp      not null,
                        end_date    timestamp      not null,
                        priority    int            not null,
                        price       decimal(10, 2) not null,
                        currency    varchar(3)     not null
);

create index idx_prices_lookup on prices (brand_id, product_id, start_date, end_date);
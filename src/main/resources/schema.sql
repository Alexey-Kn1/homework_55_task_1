create table customers
(
	id serial,
	name varchar(150) not null,
	surname varchar(150) not null,
	age smallint not null,
	phone_number varchar(20) not null,

	primary key (id)
);

create table orders
(
	id serial,
	date timestamp not null,
	customer_id integer not null,
	product_name varchar(150) not null,
	amount real not null,

	primary key (id),
	foreign key (customer_id) references customers (id)
);

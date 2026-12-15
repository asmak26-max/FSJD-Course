use tektrack;

create table users (
u_id int auto_increment primary key,
username varchar(10) UNIQUE not null,
password varchar(80) not null,
role varchar(10) not null
);

select * from users;

update users set role = 'ADMIN' where username = 'sam124'; 

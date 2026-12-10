-- DATABASES & SQL : MYSQL , CRUD OPS.

create database TekTrack;
use TekTrack;

create table interns(
intern_Id int auto_increment primary key,
name varchar(20) not null,
email varchar(20) not null unique,
college varchar(10) 
);

create table tasks(
task_Id int auto_increment primary key,
intern_Id int ,
title varchar(20) not null,
priority int Default 3,
done_status char(1) default 'N',
foreign key (intern_Id) references interns (intern_Id)
);

/*
 FOREIGN KEY (child_column)
REFERENCES parent_table(parent_column); */

insert into interns(name,email,college) values
('Stark Tony', 'st23@mail.com', 'Sunrise'),
('Starry Milta', 'stml@mail.com', null);

insert into tasks(intern_Id,title,priority,done_status) values
(1,'Install Jdk', 1,'Y'),
(2,'Solve db error', 2,'N');

select * from interns ;
select * from tasks;

-- filter rows using WHERE  
select * from interns where name like '%M%' ;
select * from tasks where done_status = 'N' AND priority <= 3 ;
select * from interns where college IS NULL ;

-- order , limit , update , delete 
insert into tasks(intern_Id,title,priority,done_status) values
(1,'Install Mysql', 3,'N'),
(2,'Create databases', 4,'N');

select * from tasks order by priority ASC limit 3;
update interns set name = 'Clara James' where intern_Id=2;
delete from tasks where task_Id = 4;

-- combine , group , count 
SELECT t.title, i.name FROM tasks t JOIN interns i ON t.task_Id= i.intern_Id;
SELECT t.title, i.name FROM tasks t LEFT JOIN interns i ON t.task_Id= i.intern_Id;
SELECT t.title, i.name FROM tasks t RIGHT JOIN interns i ON t.task_Id= i.intern_Id;

SELECT t.title, i.name FROM tasks t LEFT JOIN interns i ON t.task_Id= i.intern_Id
UNION
SELECT t.title, i.name FROM tasks t RIGHT JOIN interns i ON t.task_Id= i.intern_Id;

insert into tasks(intern_Id,title,priority,done_status) values
(1,'Install python', 1,'Y'),
(1,'Solve file error', 2,'N');

-- foreign Key Use
SELECT i.name,COUNT(t.task_Id) as total FROM tasks t LEFT JOIN interns i 
ON t.intern_Id= i.intern_Id
GROUP BY i.intern_Id, i.name;

insert into interns(name,email,college) values
('Cabby Curb', 'ccly3@mail.com', 'Bosco FF.');

-- interns—including those who currently have 0 tasks
SELECT i.name,COUNT(t.task_Id) as total 
FROM  interns i LEFT JOIN  tasks t
ON t.intern_Id= i.intern_Id
GROUP BY i.intern_Id, i.name;


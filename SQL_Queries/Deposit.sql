show databases;

use bankmanagementsystem;

show tables;

CREATE TABLE bank (
    pin VARCHAR(10),
    date VARCHAR(50),
    type VARCHAR(20),
    amount VARCHAR(20)
);

select * from bank;
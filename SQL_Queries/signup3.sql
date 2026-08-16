show databases;

use bankmanagementsystem;

show tables;

CREATE TABLE signupthree (
    formno VARCHAR(20),
    accountType VARCHAR(50),
    cardnumber VARCHAR(30),
    pinnumber VARCHAR(10),
    facility VARCHAR(200)
);

select * from signupthree;

DELETE FROM signupthree WHERE pinnumber = 0132;

CREATE TABLE login (
    formno VARCHAR(20),
    cardnumber VARCHAR(30),
    pin VARCHAR(10)
);

select * from login;

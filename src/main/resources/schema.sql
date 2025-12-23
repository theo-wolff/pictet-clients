create table CLIENTS(
  ID BIGINT AUTO_INCREMENT PRIMARY KEY,
  FIRST_NAME varchar(100) not null,
  LAST_NAME varchar(100) not null,
  EMAIL varchar(100) not null unique
);
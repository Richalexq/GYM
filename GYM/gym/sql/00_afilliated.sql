Create table Affiliated (
user_ID INT primary key
, name varchar(50) not null 
, last_Name varchar(50) not null 
, N_phone varchar(100) not null 
, email varchar(100) UNIQUE
, address varchar(100)
, member_ID INT 
, coach_ID INT 
, date datetime )


Create table Coach (
coach_ID INT 
,Name varchar (100)
,last_Name varchar(100)
,speciality varchar(100)
)

Create table Member (
member_ID INT 
, members_name varchar (100)
, mebers_type varchar (100)
, price_ID INT 
, duration varchar (100)
, shop_date DATE
, expirationDate DATE
)

Create table Price (
price_ID INT 
, members_name varchar (100)
, mebers_type varchar (100)
, price INT 
, duration varchar (100)
)


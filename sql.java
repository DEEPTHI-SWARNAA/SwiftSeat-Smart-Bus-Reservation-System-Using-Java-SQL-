package busreservation;

public class sql {

}
/*
Setting environment for using XAMPP for Windows.
Dell@DESKTOP-IF8M4TG c:\users\dell\downloads\d\xampp
# mysql -u root;
ERROR 1045 (28000): Access denied for user 'root;'@'localhost' (using password: NO)

Dell@DESKTOP-IF8M4TG c:\users\dell\downloads\d\xampp
# mysql -u root;
ERROR 1045 (28000): Access denied for user 'root;'@'localhost' (using password: NO)

Dell@DESKTOP-IF8M4TG c:\users\dell\downloads\d\xampp
# mysql -u root -p
Enter password:
Welcome to the MariaDB monitor.  Commands end with ; or \g.
Your MariaDB connection id is 10
Server version: 10.4.32-MariaDB mariadb.org binary distribution

Copyright (c) 2000, 2018, Oracle, MariaDB Corporation Ab and others.

Type 'help;' or '\h' for help. Type '\c' to clear the current input statement.

MariaDB [(none)]> create database bus;
Query OK, 1 row affected (0.003 sec)

MariaDB [(none)]> use bus;
Database changed
MariaDB [bus]> create table buss(
    -> id int primary key,
    -> ac boolean,
    -> capacity int);
Query OK, 0 rows affected (0.027 sec)

MariaDB [bus]> insert into bus values(1,1,2);
ERROR 1146 (42S02): Table 'bus.bus' doesn't exist
MariaDB [bus]> insert into buss values(1,1,2);
Query OK, 1 row affected (0.020 sec)

MariaDB [bus]> insert into buss values(2,1,48);
Query OK, 1 row affected (0.003 sec)

MariaDB [bus]> insert into buss values(3,0,52);
Query OK, 1 row affected (0.002 sec)

MariaDB [bus]> select * from buss;
+----+------+----------+
| id | ac   | capacity |
+----+------+----------+
|  1 |    1 |        2 |
|  2 |    1 |       48 |
|  3 |    0 |       52 |
+----+------+----------+
3 rows in set (0.004 sec)

MariaDB [bus]> create table booking(
    -> passenger_name varchar(30),
    -> bus_no int,
    -> travel_date date);
Query OK, 0 rows affected (0.012 sec)

MariaDB [bus]> select * from booking;
Empty set (0.002 sec)

MariaDB [bus]> create table booking(*/
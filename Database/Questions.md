# Lab 2 
## Part A: normalize

**Task 1** Identify a data repetition (data redundancy) in the table and explain 
what problem it causes when updating data.

The owners name and phone number are repeated in several rows, Anna Berg appears 3 times for example. So does the 
pet Rex. If Anna's phone number changes we have to update it in 3 rows instead of just one. If we miss one of the
rows then the same person will have different phone numbers, and we don't know which one to use. 

**Task 5** Break against two rules, show the error message.

**Foreign key, a visit must belong to an existing pet**
```sql
insert into visit (visit_date, diagnosis, fee, pet_id)
values ('2027.01.01','testVisit', 100, 999);
```
`[23000][1452] Cannot add or update a child row: a foreign key constraint fails (`vetclinic`.`visit`, CONSTRAINT `visit_ibfk_1` FOREIGN KEY (`pet_id`) REFERENCES `pet` (`pet_id`)`

**Fee can't be below 0:**
```sql 
insert into visit (visit_date, diagnosis, fee, pet_id)
value ('2026-03-15', 'Vaccination', -200, (select pet_id from pet where pet_name = 'Rex'));
```
`[HY000][3819] Check constraint 'visit_chk_1' is violated.`

**Phone number can't be a dublicate:**
```sql
insert into owner ( owner_name, owner_phone)
value ('Fred Karlsson', '070-111 11 11');
```
`[23000][1062] Duplicate entry '070-111 11 11' for key 'owner.owner_phone'`

## Part C: Connecting Java to the database

**Task 7** List all pets with JDBC and with JPA and compare the SQL.

**SQL from the JDBC**

```sql 
select * from pet
```

**SQL logged from JPA**
```sql
[Hibernate]
select
    p1_0.pet_id,
    p1_0.pet_name,
    s1_0.species_id,
    s1_0.species_name
from
    pet p1_0
        join
    species s1_0
    on s1_0.species_id=p1_0.species_id
```

**Differences:** 
In JDBC I write the SQL myself, which can lead to errors in my own spelling. `select * from pet` get every column from pet, including `owner_id` and `species_id`, but I only print the ID and name. I read the values manually from the ResultSet.
In JPA I write a JPQL query with the `pet` and `species` entity and Hibernate generates the SQL automatically. It only selects the mapped columns, which means no useless additional information that is not asked for. I also used Join fetch for adding to every pet it's species. Hibernates uses p1_0, s1_0 and creates objects in java. 
For this project JDBC is easier to use, I write the SQL myself and see what happens. JPA needs more setup, but is less writing in bigger projects and fewer chances for spelling mistakes in SQL. 

## Part D: Advanced (VG)

**Task 9** Explain what anomaly this prevents
Before the change, the species table was stored as text in every pet row, which means values like "Hund" were repeated. Now each species is stored in an extra table and `pet` refers to it with a foreign key. 
This prevents an **update** anomaly, if a species name has to be changed or a typing mistake needs to be fixed we only update one row instead of one by one. Some rows could be missed and the same species could end up with different names in the database. Using an extra table prevents from this anomaly. 

**Task 10** When not to normalize  
**Normalization** means organizing data in a database so that each piece of information 
is stored only once. We split the data into several tables and connect them with 
keys. This avoids repeated data and mistakes when we update, add or delete data.

In some situations it is better not to normalize, for example when putting a price. 
If a person paid a fee last week, and the clinic changes the price this week to another one. The fee from last week would also update to the new one and old saved data would be changed. Therefore, we store the fee in every visit, even tho similar prices are repeated. Additionally, reading data is faster than writing data. Reading data is easier if it is already stored together, without extra joins or changes. 
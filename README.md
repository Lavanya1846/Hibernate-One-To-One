# Hibernate One-to-One Mapping (Student & Address)

This project demonstrates a **One-to-One relationship** using Hibernate ORM between `Students` and `Address` entities.

## Technologies Used

* Java
* Hibernate ORM
* MySQL
* Maven

## Project Description

In this project, each **Student has exactly one Address**, and the relationship is maintained using a **foreign key (`address_id`)** in the `Students` table.

The mapping is implemented using Hibernate annotations such as:

* `@OneToOne`
* `@JoinColumn`
* `@Entity`
* `@Id`
* `@GeneratedValue`

## Database Design

### Students Table

* id (Primary Key)
* name
* email
* phone
* address_id (Foreign Key)

### Address Table

* id (Primary Key)
* city
* street
* state
* zipcode

## Features

* Insert Student with Address
* Automatic persistence of related entity using Cascade
* Demonstrates basic entity relationship mapping in Hibernate

## Learning Outcome

* Understanding One-to-One mapping
* Working with foreign keys in Hibernate
* Using Hibernate annotations for relationships
* Managing entity associations


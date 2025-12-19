# Spring Boot Starter Project

## Overview

This is a simple Spring Boot backend project created to help beginners understand the core structure of a Spring Boot application.  
The project demonstrates how to build a RESTful backend using Spring Boot, Spring Data JPA, and PostgreSQL, with the database running inside a Docker container.

## Project Structure

The project follows a standard layered architecture:

### Entity Layer
- Defines database tables using JPA annotations
- Maps Java objects to PostgreSQL tables

### Repository Layer
- Uses Spring Data JPA
- Handles database operations such as CRUD (Create, Read, Update, Delete)

### Service Layer
- Contains business logic
- Acts as a bridge between Controller and Repository layers

### Controller Layer
- Exposes REST APIs
- Handles HTTP requests and responses

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL
- Docker
- Maven

## JPA Configuration

The project uses JPA annotations to map Java classes to database tables. Common annotations used include:

- `@Entity` – Marks a class as a JPA entity
- `@Id` – Defines the primary key of the entity
- `@GeneratedValue` – Specifies how the primary key is generated

Spring Boot automatically handles object–relational mapping and table creation based on these annotations.

## Purpose of This Project

- Learn the basic structure of a Spring Boot application
- Understand the responsibilities of Entity, Repository, Service, and Controller layers
- Practice building RESTful APIs with Spring Boot
- Learn how to integrate Spring Boot with PostgreSQL using Spring Data JPA
- Understand how to use Docker to run a database container
- Gain hands-on experience with JPA annotations and ORM concepts



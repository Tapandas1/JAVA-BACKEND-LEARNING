package com.example;

/*
========================================================
        SPRING CORE — SERVICE & REPOSITORY
========================================================


1. @SERVICE
--------------------------------------------------------

@Service tells Spring that a class contains
business/service logic.

Example:

@Service
public class EmployeeService {

}


========================================================
2. @REPOSITORY
========================================================

@Repository tells Spring that a class is responsible
for data access.

Example:

@Repository
public class EmployeeRepository {

}


========================================================
3. SERVICE RESPONSIBILITY
========================================================

Service contains BUSINESS LOGIC.

Examples:

- Validation
- Calculations
- Business rules
- Checking conditions
- Calling repositories
- Combining multiple operations


Example:

EmployeeService
      ↓
validate employee
      ↓
check business rules
      ↓
repository.save()


========================================================
4. REPOSITORY RESPONSIBILITY
========================================================

Repository handles DATA ACCESS.

Examples:

save()
findAll()
findById()
update()
delete()


Later it will communicate with:

MySQL
   ↑
JPA / Hibernate
   ↑
Repository


========================================================
5. DEPENDENCY INJECTION
========================================================

EmployeeService needs EmployeeRepository.

Therefore:

Repository = dependency


Constructor:

public EmployeeService(
        EmployeeRepository repository
) {

    this.repository = repository;
}


Spring injects the Repository Bean.


========================================================
6. LAYERED ARCHITECTURE
========================================================

Current:

Main
 ↓
Service
 ↓
Repository


Later:

Client
 ↓
Controller
 ↓
Service
 ↓
Repository
 ↓
Database


========================================================
7. WHY SERVICE LAYER?
========================================================

We don't want business logic inside Controller.

BAD:

Controller
 ↓
Validation
 ↓
Business logic
 ↓
Database


Better:

Controller
 ↓
Service
 ↓
Repository


========================================================
8. WHY REPOSITORY LAYER?
========================================================

Repository separates database/data-access logic
from business logic.

Service should not directly contain SQL/database
code.


========================================================
9. SIMPLE MEMORY TRICK
========================================================

Controller:

"Receive the request."


Service:

"Decide what should happen."


Repository:

"Get/save the data."


Database:

"Store the data."


========================================================
10. IMPORTANT ANNOTATIONS
========================================================

@Component
    ↓
Generic Spring component

@Service
    ↓
Business logic

@Repository
    ↓
Data access

@Controller
    ↓
Web/API layer


========================================================
NEXT
========================================================

Multiple Beans
     ↓
@Qualifier
     ↓
@Primary

Then:

Bean Scope
Bean Lifecycle


========================================================
*/
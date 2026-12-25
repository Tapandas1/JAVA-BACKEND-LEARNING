package com.example;

/*
========================================================
              SPRING CORE
       BEAN SCOPE + BEAN LIFECYCLE
========================================================


========================================================
1. BEAN SCOPE
========================================================

Bean Scope answers:

"How many objects should Spring create?"


========================================================
2. SINGLETON
========================================================

Default Spring Bean scope.

One Bean instance per Spring Container.


Example:

@Component
public class EmployeeService {
}


Spring creates one object.

If we request it again:

context.getBean(EmployeeService.class)

Spring returns the same object.


Example:

bean1 == bean2

Result:

true


========================================================
3. PROTOTYPE
========================================================

Prototype creates a new object whenever
the Bean is requested.


Example:

@Component
@Scope("prototype")
public class Employee {
}


Request 1:

Object A


Request 2:

Object B


Therefore:

object1 == object2

Result:

false


========================================================
4. SINGLETON VS PROTOTYPE
========================================================

Singleton:

Request → Object A
Request → Object A
Request → Object A


Prototype:

Request → Object A
Request → Object B
Request → Object C


========================================================
5. BEAN LIFECYCLE
========================================================

Basic lifecycle:

Bean definition
      ↓
Constructor
      ↓
Dependency Injection
      ↓
@PostConstruct
      ↓
Bean ready
      ↓
Application uses Bean
      ↓
@PreDestroy
      ↓
Bean destroyed


========================================================
6. @POSTCONSTRUCT
========================================================

Runs after Bean creation and dependency injection.

Example:

@PostConstruct
public void init() {

    System.out.println("Bean initialized");
}


Common use:

- Initialization
- Loading configuration
- Preparing cache
- Startup setup


========================================================
7. @PREDESTROY
========================================================

Runs before the Bean is destroyed.

Example:

@PreDestroy
public void destroy() {

    System.out.println("Bean destroyed");
}


Common use:

- Cleanup
- Closing resources
- Releasing resources
- Shutdown operations


========================================================
8. IMPORTANT
========================================================

For now, remember:

Singleton
    ↓
Default scope
    ↓
One instance


Prototype
    ↓
New instance when requested


@PostConstruct
    ↓
Initialization


@PreDestroy
    ↓
Cleanup


========================================================
9. SPRING CORE COMPLETE
========================================================

IoC
DI
Beans
ApplicationContext
@Component
Component Scanning
Constructor Injection
Setter Injection
Field Injection
@Configuration
@Bean
@Service
@Repository
@Qualifier
@Primary
Bean Scope
Bean Lifecycle


========================================================
NEXT
========================================================

SPRING BOOT ⭐⭐⭐
        ↓
REST API
        ↓
Controller
        ↓
Service
        ↓
Repository
        ↓
DTO
        ↓
Validation
        ↓
Exception Handling
        ↓
JPA / Hibernate
        ↓
MySQL


========================================================
*/
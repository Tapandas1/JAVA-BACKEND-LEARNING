package com.example;

/*
==========================================================
                  SPRING CORE NOTES
==========================================================


1. SPRING
----------------------------------------------------------

Spring is a Java framework used to build
loosely coupled and maintainable applications.

One of its most important features is:

Dependency Management


==========================================================
2. IoC
==========================================================

IoC = Inversion of Control

Normally our code creates objects:

Engine engine =
        new Engine();

Car car =
        new Car(engine);


With Spring:

Spring Container
       ↓
creates objects
       ↓
manages objects
       ↓
connects dependencies


Control over object creation is moved
from our code to Spring.


==========================================================
3. SPRING CONTAINER
==========================================================

Spring Container is responsible for:

1. Creating objects
2. Managing objects
3. Injecting dependencies
4. Managing Bean lifecycle


Example:

ApplicationContext


==========================================================
4. APPLICATIONCONTEXT
==========================================================

ApplicationContext is a Spring IoC container.

Example:

ApplicationContext context =
    new AnnotationConfigApplicationContext(
        "com.example"
    );


It starts the Spring container.


==========================================================
5. BEAN
==========================================================

A Bean is an object managed by Spring.

Example:

@Component
public class Engine {
}


Spring creates and manages an Engine object.


==========================================================
6. @COMPONENT
==========================================================

@Component tells Spring:

"Create and manage an object of this class."


Example:

@Component
public class Engine {
}


@Component
public class Car {
}


Both become Spring Beans.


==========================================================
7. DEPENDENCY
==========================================================

If one class needs another class,
the second class is called a dependency.


Example:

Car needs Engine.

Therefore:

Engine = Dependency
Car = Dependent object


==========================================================
8. DEPENDENCY INJECTION
==========================================================

DI means providing a dependency
from outside instead of creating it
inside the dependent class.


Example:

public Car(Engine engine) {

    this.engine = engine;
}


Engine is injected through constructor.


==========================================================
9. CONSTRUCTOR INJECTION
==========================================================

Dependency is provided through
the constructor.


Example:

public Car(Engine engine) {

    this.engine = engine;
}


This is the preferred approach for
required dependencies.


==========================================================
10. @AUTOWIRED
==========================================================

@Autowired tells Spring to inject
a dependency.

Example:

@Autowired
public Car(Engine engine) {

    this.engine = engine;
}


IMPORTANT:

If a class has only ONE constructor,
modern Spring can automatically use it
for dependency injection.

Therefore:

public Car(Engine engine) {

    this.engine = engine;
}

is enough.


==========================================================
11. SPRING FLOW
==========================================================

Application starts
       ↓
Spring Container starts
       ↓
Scans classes
       ↓
Finds @Component
       ↓
Creates Beans
       ↓
Finds dependencies
       ↓
Injects dependencies
       ↓
Application is ready


==========================================================
12. WITHOUT SPRING
==========================================================

Main
 ↓
new Engine()
 ↓
new Car(engine)


Developer manages objects.


==========================================================
13. WITH SPRING
==========================================================

ApplicationContext
       ↓
Spring Container
       ↓
Engine Bean
       ↓
Car Bean
       ↓
Engine injected into Car


Spring manages objects.


==========================================================
14. IMPORTANT DIFFERENCE
==========================================================

IoC:

WHO controls object creation?

Answer:

Spring.


DI:

HOW is the dependency provided?

Answer:

Spring injects the dependency.


==========================================================
15. DI DOES NOT REQUIRE SPRING
==========================================================

DI can be done manually:

Engine engine =
        new Engine();

Car car =
        new Car(engine);


Spring simply automates dependency
management.


==========================================================
16. CURRENT PROJECT
==========================================================

SpringWithSpring

Main
 ↓
ApplicationContext
 ↓
Spring Container
 ↓
Engine Bean
 ↓
Car Bean
 ↓
Constructor Injection


==========================================================
17. IMPORTANT ANNOTATIONS SO FAR
==========================================================

@Component
    ↓
Creates Spring Bean

@Autowired
    ↓
Requests dependency injection


==========================================================
NEXT
==========================================================

@Bean
@Service
@Repository
Component scanning
Multiple implementations
Constructor Injection
ApplicationContext
Bean lifecycle


==========================================================
*/
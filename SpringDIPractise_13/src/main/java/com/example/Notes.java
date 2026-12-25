package com.example;

/*
========================================================
             SPRING DI — QUICK NOTES
========================================================


1. COMPONENT SCANNING
--------------------------------------------------------

Spring scans configured packages and finds classes
annotated with:

@Component
@Service
@Repository
@Controller

Those classes become Spring Beans.


Example:

@Component
public class Engine {
}


========================================================
2. @AUTOWIRED
========================================================

@Autowired tells Spring:

"Find a suitable Bean and inject it here."


Can be used with:

Constructor
Setter
Field


========================================================
3. CONSTRUCTOR INJECTION
========================================================

Example:

public Car(Engine engine) {

    this.engine = engine;
}


Engine is provided when Car is created.


BEST FOR:

Required dependencies.


IMPORTANT:

If the class has only ONE constructor,
@Autowired is not required.


========================================================
4. SETTER INJECTION
========================================================

Example:

@Autowired
public void setEngine(Engine engine) {

    this.engine = engine;
}


Car is created first.

Then Spring calls setEngine().


BEST FOR:

Optional or changeable dependencies.


========================================================
5. FIELD INJECTION
========================================================

Example:

@Autowired
private Engine engine;


Spring directly injects Engine into the field.


Easy to write but generally NOT preferred
for required dependencies.


========================================================
6. PREFERRED APPROACH
========================================================

Constructor Injection ⭐⭐⭐

Why?

- Required dependency is obvious
- Supports final fields
- Easier testing
- Object cannot be created without dependency
- Better maintainability


========================================================
7. SIMPLE MEMORY TRICK
========================================================

Constructor:

"I NEED this dependency to exist."


Setter:

"I CAN receive this dependency later."


Field:

"SPRING, PUT the dependency directly here."


========================================================
8. CURRENT FLOW
========================================================

@Component
     ↓
Component Scanning
     ↓
Spring Bean
     ↓
Dependency Injection
     ↓
Constructor / Setter / Field


========================================================
*/
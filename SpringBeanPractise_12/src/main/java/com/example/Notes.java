package com.example;

/*
==========================================================
              SPRING CORE
           @CONFIGURATION + @BEAN
==========================================================


1. @CONFIGURATION
----------------------------------------------------------

@Configuration tells Spring that a class contains
Bean configuration.

Example:

@Configuration
public class AppConfig {
}


It is commonly used to define Beans explicitly.


==========================================================
2. @BEAN
==========================================================

@Bean tells Spring to manage the object returned
by a method as a Spring Bean.

Example:

@Bean
public Engine engine() {

    return new Engine("Petrol");
}


Spring manages the returned Engine object.


==========================================================
3. @COMPONENT VS @BEAN
==========================================================

@Component:

@Component
public class Engine {
}


Spring discovers the class through
component scanning.


@Bean:

@Bean
public Engine engine() {

    return new Engine("Petrol");
}


We explicitly tell Spring how to create
the object.


==========================================================
4. SIMPLE DIFFERENCE
==========================================================

@Component
    ↓
Put annotation on CLASS
    ↓
Spring discovers the class


@Bean
    ↓
Put annotation on METHOD
    ↓
Method creates and returns the Bean


==========================================================
5. WHY USE @BEAN?
==========================================================

Use @Bean when:

1. You need custom object creation.
2. You need constructor parameters.
3. You need special configuration.
4. The class is from a third-party library.
5. You cannot modify the original class.


==========================================================
6. EXAMPLE
==========================================================

@Configuration
public class AppConfig {

    @Bean
    public Engine engine() {

        return new Engine("Petrol");
    }
}


==========================================================
7. DEPENDENCY INJECTION WITH @BEAN
==========================================================

@Bean
public Car car() {

    return new Car(engine());
}


Car needs Engine.

Engine is provided to Car.


Flow:

Engine Bean
    ↓
Car Bean
    ↓
Engine injected


==========================================================
8. APPLICATION CONTEXT
==========================================================

ApplicationContext starts the Spring Container.

Example:

ApplicationContext context =
    new AnnotationConfigApplicationContext(
        AppConfig.class
    );


==========================================================
9. GETTING A BEAN
==========================================================

Example:

Car car =
    context.getBean(Car.class);


Spring returns the Car Bean.


==========================================================
10. DEFAULT BEAN SCOPE
==========================================================

By default, Spring Beans are Singleton.

Example:

Car car1 =
    context.getBean(Car.class);

Car car2 =
    context.getBean(Car.class);


car1 == car2

Result:

true


Both refer to the same Bean instance.


==========================================================
11. INDUSTRY USE
==========================================================

@Bean is commonly used for configuring:

- Database-related objects
- REST clients
- ObjectMapper
- PasswordEncoder
- Security components
- External API clients
- Third-party library objects


==========================================================
12. MEMORY TRICK
==========================================================

@Component:

"Spring, discover this CLASS."


@Bean:

"Spring, use this METHOD to create
and manage this OBJECT."


==========================================================
13. CURRENT SPRING CORE PROGRESS
==========================================================

✅ Spring
✅ IoC
✅ DI
✅ Beans
✅ ApplicationContext
✅ @Component
✅ Constructor Injection
✅ @Configuration
✅ @Bean

NEXT:

Component Scanning
@Autowired
@Service
@Repository
Qualifier
Primary
Bean Scope
Bean Lifecycle


==========================================================
*/
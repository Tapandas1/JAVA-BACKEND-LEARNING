package com.example;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // ==============================================
        // START SPRING CONTAINER
        // ==============================================

        ApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.example"
                );


        // ==============================================
        // GET SERVICE BEAN
        // ==============================================

        EmployeeService service =
                context.getBean(
                        EmployeeService.class
                );


        // ==============================================
        // CREATE EMPLOYEES
        // ==============================================

        Employee employee1 =
                new Employee(
                        1,
                        "Rahul",
                        "IT"
                );


        Employee employee2 =
                new Employee(
                        2,
                        "Priya",
                        "HR"
                );


        // ==============================================
        // SAVE EMPLOYEES
        // ==============================================

        service.addEmployee(employee1);

        service.addEmployee(employee2);


        // ==============================================
        // GET EMPLOYEES
        // ==============================================

        System.out.println(
                service.getEmployees()
        );
    }
}
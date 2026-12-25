package com.example;

import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EmployeeRepository {

    /*
    ====================================================
    @Repository
    ====================================================

    This tells Spring:

    "This class is responsible for data access."

    In a real application, this class would communicate
    with a database.

    For now, we'll use an ArrayList so we can focus
    on understanding Spring.
    */

    private List<Employee> employees =
            new ArrayList<>();


    // Save employee
    public void save(Employee employee) {

        employees.add(employee);

        System.out.println(
                "Employee saved in repository."
        );
    }


    // Get all employees
    public List<Employee> findAll() {

        return employees;
    }
}
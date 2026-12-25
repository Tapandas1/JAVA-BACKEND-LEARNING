package com.example;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    /*
    ====================================================
    @Service
    ====================================================

    This class contains business logic.

    EmployeeService needs EmployeeRepository.

    Therefore:

    EmployeeRepository
            ↓
       dependency
            ↓
    EmployeeService
    */


    private final EmployeeRepository repository;


    // =================================================
    // CONSTRUCTOR INJECTION
    // =================================================

    public EmployeeService(
            EmployeeRepository repository
    ) {

        this.repository = repository;
    }


    // =================================================
    // BUSINESS METHOD
    // =================================================

    public void addEmployee(Employee employee) {

        /*
        Business logic could go here.

        Example:

        validation
        calculations
        checking conditions
        etc.
        */

        if (employee.getName() == null ||
                employee.getName().isBlank()) {

            System.out.println(
                    "Employee name cannot be empty."
            );

            return;
        }


        repository.save(employee);
    }


    // =================================================
    // GET EMPLOYEES
    // =================================================

    public List<Employee> getEmployees() {

        return repository.findAll();
    }
}
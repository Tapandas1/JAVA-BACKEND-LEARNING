public class Main {

    public static void main(String[] args) {

        // ==========================================
        // 1. CLASS & OBJECT
        // ==========================================

        // Developer is a class.
        // developer1 is an object of Developer.
        Developer developer1 = new Developer(
                101,
                "Rahul",
                60000,
                "Java"
        );

        // Manager is a class.
        // manager1 is an object of Manager.
        Manager manager1 = new Manager(
                201,
                "Amit",
                90000,
                5
        );


        // ==========================================
        // 2. CONSTRUCTOR
        // ==========================================

        // The constructor automatically runs when
        // we use "new Developer()" or "new Manager()".

        System.out.println("----- Developer -----");

        developer1.displayEmployee();

        System.out.println();

        System.out.println("----- Manager -----");

        manager1.displayEmployee();


        // ==========================================
        // 3. ENCAPSULATION
        // ==========================================

        // We cannot do this:
        //
        // developer1.salary = -5000;
        //
        // because salary is private.

        // Instead we use the setter.
        developer1.setSalary(65000);

        System.out.println();
        System.out.println("Updated Salary: "
                + developer1.getSalary());


        // ==========================================
        // 4. INHERITANCE
        // ==========================================

        // Developer and Manager inherit from Employee.
        //
        // Therefore they can use:
        //
        // getName()
        // getSalary()
        // getId()
        // displayEmployee()
        //
        // without writing those methods again.


        // ==========================================
        // 5. POLYMORPHISM
        // ==========================================

        // Parent reference
        //       ↓
        Employee employee1 = developer1;

        Employee employee2 = manager1;

        // Same method:
        // work()
        //
        // But different behavior.

        employee1.work();

        employee2.work();


        // ==========================================
        // 6. ABSTRACTION
        // ==========================================

        // We cannot do:
        //
        // Employee employee = new Employee(...);
        //
        // because Employee is abstract.

        // Instead, Employee provides the common
        // structure while Developer and Manager
        // provide their own implementation of work().


        // ==========================================
        // 7. INTERFACE
        // ==========================================

        EmployeeBenefits benefits1 = developer1;
        EmployeeBenefits benefits2 = manager1;

        benefits1.provideBenefits();
        benefits2.provideBenefits();
    }
}
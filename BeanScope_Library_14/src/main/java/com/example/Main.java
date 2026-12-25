package com.example;


//Spring Bean
//import org.springframework.context.ApplicationContext;
//import org.springframework.context.annotation.AnnotationConfigApplicationContext;
//
//public class Main {
//
//    public static void main(String[] args) {
//
//        // =============================================
//        // START SPRING CONTAINER
//        // =============================================
//
//        ApplicationContext context =
//                new AnnotationConfigApplicationContext(
//                        "com.example"
//                );
//
//
//        // =============================================
//        // SINGLETON
//        // =============================================
//
//        System.out.println(
//                "\n--- Singleton Test ---"
//        );
//
//        SingletonBean singleton1 =
//                context.getBean(SingletonBean.class);
//
//        SingletonBean singleton2 =
//                context.getBean(SingletonBean.class);
//
//
//        System.out.println(
//                "Same object? " +
//                        (singleton1 == singleton2)
//        );
//
//
//        // =============================================
//        // PROTOTYPE
//        // =============================================
//
//        System.out.println(
//                "\n--- Prototype Test ---"
//        );
//
//        PrototypeBean prototype1 =
//                context.getBean(PrototypeBean.class);
//
//        PrototypeBean prototype2 =
//                context.getBean(PrototypeBean.class);
//
//
//        System.out.println(
//                "Same object? " +
//                        (prototype1 == prototype2)
//        );
//    }
//}

//spring Lifecycle


import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {

        // =============================================
        // START SPRING CONTAINER
        // =============================================

        AnnotationConfigApplicationContext context =
                new AnnotationConfigApplicationContext(
                        "com.example"
                );


        // =============================================
        // GET BEAN
        // =============================================

        EmployeeBean employee =
                context.getBean(EmployeeBean.class);


        employee.work();


        // =============================================
        // CLOSE SPRING CONTAINER
        // =============================================

        context.close();
    }
}
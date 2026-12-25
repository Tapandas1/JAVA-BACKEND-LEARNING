import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class FunctionalInterfaceExample {

    public static void main(String[] args) {

        /*
        ========================================================
                    FUNCTIONAL INTERFACES
        ========================================================

        Functional Interface:

        An interface containing ONE abstract method.

        Java provides many ready-made functional interfaces.

        Predicate
        Consumer
        Supplier
        Function
        */


        // =====================================================
        // 1. PREDICATE
        // =====================================================

        /*
        Predicate<T>

        Takes input
        ↓
        returns true/false

        Use when you want to CHECK something.
        */

        Predicate<Integer> isAdult =
                age -> age >= 18;


        System.out.println(
                isAdult.test(20)
        );

        System.out.println(
                isAdult.test(15)
        );


        // =====================================================
        // 2. CONSUMER
        // =====================================================

        /*
        Consumer<T>

        Takes input
        ↓
        performs an action
        ↓
        returns nothing

        Main method:

        accept()
        */

        Consumer<String> printName =
                name -> System.out.println(
                        "Employee: " + name
                );


        printName.accept("Rahul");
        printName.accept("Amit");


        // =====================================================
        // 3. SUPPLIER
        // =====================================================

        /*
        Supplier<T>

        Takes NO input
        ↓
        provides/returns a value

        Main method:

        get()
        */

        Supplier<String> companyName =
                () -> "TCS";


        System.out.println(
                companyName.get()
        );


        // =====================================================
        // 4. FUNCTION
        // =====================================================

        /*
        Function<T, R>

        T = input type
        R = return type

        Input
        ↓
        processing
        ↓
        output

        Main method:

        apply()
        */

        Function<String, Integer> getNameLength =
                name -> name.length();


        int length =
                getNameLength.apply("Rahul");


        System.out.println(length);


        /*
        ========================================================
                        EASY MEMORY TRICK
        ========================================================

        Predicate
        → CHECK

        Consumer
        → DO SOMETHING

        Supplier
        → GIVE SOMETHING

        Function
        → TRANSFORM SOMETHING
        */
    }
}
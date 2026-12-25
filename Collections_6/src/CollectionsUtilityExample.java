import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CollectionsUtilityExample {

    public static void main(String[] args) {

        List<Integer> numbers =
                new ArrayList<>();

        numbers.add(50);
        numbers.add(10);
        numbers.add(40);
        numbers.add(20);
        numbers.add(30);


        System.out.println(numbers);


        // =====================================================
        // sort()
        // =====================================================

        Collections.sort(numbers);

        System.out.println(
                "Sorted: " + numbers
        );


        // =====================================================
        // reverse()
        // =====================================================

        Collections.reverse(numbers);

        System.out.println(
                "Reversed: " + numbers
        );


        // =====================================================
        // min()
        // =====================================================

        System.out.println(
                "Minimum: "
                        + Collections.min(numbers)
        );


        // =====================================================
        // max()
        // =====================================================

        System.out.println(
                "Maximum: "
                        + Collections.max(numbers)
        );


        // =====================================================
        // frequency()
        // =====================================================

        numbers.add(20);
        numbers.add(20);

        System.out.println(
                "Frequency of 20: "
                        + Collections.frequency(
                        numbers,
                        20
                )
        );


        // =====================================================
        // swap()
        // =====================================================

        Collections.swap(
                numbers,
                0,
                1
        );

        System.out.println(
                "After swap: " + numbers
        );


        // =====================================================
        // fill()
        // =====================================================

        List<String> names =
                new ArrayList<>();

        names.add("A");
        names.add("B");
        names.add("C");

        Collections.fill(
                names,
                "Employee"
        );

        System.out.println(names);


        // =====================================================
        // binarySearch()
        // =====================================================

        List<Integer> sortedNumbers =
                new ArrayList<>();

        sortedNumbers.add(10);
        sortedNumbers.add(20);
        sortedNumbers.add(30);
        sortedNumbers.add(40);


        int index =
                Collections.binarySearch(
                        sortedNumbers,
                        30
                );

        System.out.println(
                "Index of 30: " + index
        );
    }
}
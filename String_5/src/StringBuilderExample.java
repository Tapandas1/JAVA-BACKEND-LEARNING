public class StringBuilderExample {

    public static void main(String[] args) {

        // =====================================================
        // 1. CREATE STRINGBUILDER
        // =====================================================

        StringBuilder builder =
                new StringBuilder();

        System.out.println(
                "Initial: " + builder
        );


        // =====================================================
        // 2. append()
        // =====================================================
        // Adds text at the END.

        builder.append("Hello");

        builder.append(" Java");

        builder.append(" Backend");

        System.out.println(
                "After append: " + builder
        );


        // =====================================================
        // 3. length()
        // =====================================================

        System.out.println(
                "Length: " + builder.length()
        );


        // =====================================================
        // 4. capacity()
        // =====================================================
        // Shows current capacity of StringBuilder.

        System.out.println(
                "Capacity: " + builder.capacity()
        );


        // =====================================================
        // 5. charAt()
        // =====================================================

        System.out.println(
                "Character at index 0: "
                        + builder.charAt(0)
        );


        // =====================================================
        // 6. setCharAt()
        // =====================================================
        // Changes a character at an index.

        builder.setCharAt(0, 'h');

        System.out.println(
                "After setCharAt: " + builder
        );


        // =====================================================
        // 7. insert()
        // =====================================================
        // Inserts text at a specific index.

        builder.insert(
                5,
                " World"
        );

        System.out.println(
                "After insert: " + builder
        );


        // =====================================================
        // 8. delete()
        // =====================================================
        // Deletes characters.
        //
        // end index is EXCLUDED.

        builder.delete(5, 11);

        System.out.println(
                "After delete: " + builder
        );


        // =====================================================
        // 9. deleteCharAt()
        // =====================================================

        builder.deleteCharAt(0);

        System.out.println(
                "After deleteCharAt: " + builder
        );


        // =====================================================
        // 10. replace()
        // =====================================================
        // Replaces characters between start and end.
        //
        // end index is EXCLUDED.

        builder.replace(
                0,
                5,
                "Hello"
        );

        System.out.println(
                "After replace: " + builder
        );


        // =====================================================
        // 11. reverse()
        // =====================================================

        builder.reverse();

        System.out.println(
                "After reverse: " + builder
        );


        // Reverse it back
        builder.reverse();


        // =====================================================
        // 12. indexOf()
        // =====================================================

        System.out.println(
                "Index of Java: "
                        + builder.indexOf("Java")
        );


        // =====================================================
        // 13. lastIndexOf()
        // =====================================================

        System.out.println(
                "Last index of Java: "
                        + builder.lastIndexOf("Java")
        );


        // =====================================================
        // 14. substring()
        // =====================================================
        // Returns a String, NOT StringBuilder.

        String result =
                builder.substring(0, 5);

        System.out.println(
                "Substring: " + result
        );


        // =====================================================
        // 15. toString()
        // =====================================================
        // Converts StringBuilder into String.

        String finalString =
                builder.toString();

        System.out.println(
                "String: " + finalString
        );


        // =====================================================
        // 16. setLength()
        // =====================================================
        // Changes the length.
        //
        // Can be used to remove characters.

        builder.setLength(5);

        System.out.println(
                "After setLength: " + builder
        );


        // =====================================================
        // 17. append DIFFERENT DATA TYPES
        // =====================================================

        StringBuilder data =
                new StringBuilder();

        data.append("Age: ");
        data.append(25);

        data.append(", Salary: ");
        data.append(50000.50);

        data.append(", Active: ");
        data.append(true);

        System.out.println(data);


        // =====================================================
        // 18. CHAINING
        // =====================================================
        // append() returns the same StringBuilder,
        // so we can chain methods.

        StringBuilder employee =
                new StringBuilder();

        employee
                .append("Name: ")
                .append("Rahul")
                .append(", ")
                .append("Age: ")
                .append(25);

        System.out.println(employee);
    }
}
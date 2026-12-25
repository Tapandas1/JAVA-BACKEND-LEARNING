public class StringExample {

    public static void main(String[] args) {

        // =====================================================
        // 1. CREATING A STRING
        // =====================================================

        String name = "Rahul";

        System.out.println("Name: " + name);


        // =====================================================
        // 2. length()
        // =====================================================
        // Returns the number of characters.

        System.out.println(
                "Length: " + name.length()
        );


        // =====================================================
        // 3. charAt()
        // =====================================================
        // Returns character at a particular index.
        //
        // Index starts from 0.
        //
        // Rahul
        // 01234

        System.out.println(
                "Character at index 0: "
                        + name.charAt(0)
        );

        System.out.println(
                "Character at index 2: "
                        + name.charAt(2)
        );


        // =====================================================
        // 4. toUpperCase()
        // =====================================================

        System.out.println(
                "Uppercase: "
                        + name.toUpperCase()
        );


        // =====================================================
        // 5. toLowerCase()
        // =====================================================

        System.out.println(
                "Lowercase: "
                        + name.toLowerCase()
        );


        // =====================================================
        // 6. contains()
        // =====================================================
        // Checks whether String contains specific text.

        System.out.println(
                "Contains 'Rah': "
                        + name.contains("Rah")
        );

        System.out.println(
                "Contains 'Java': "
                        + name.contains("Java")
        );


        // =====================================================
        // 7. startsWith()
        // =====================================================

        System.out.println(
                "Starts with 'Ra': "
                        + name.startsWith("Ra")
        );


        // =====================================================
        // 8. endsWith()
        // =====================================================

        System.out.println(
                "Ends with 'ul': "
                        + name.endsWith("ul")
        );


        // =====================================================
        // 9. equals()
        // =====================================================
        // Compares the CONTENT of two Strings.

        String name2 = "Rahul";

        System.out.println(
                "name equals name2: "
                        + name.equals(name2)
        );


        // =====================================================
        // 10. equalsIgnoreCase()
        // =====================================================
        // Ignores uppercase/lowercase difference.

        String name3 = "RAHUL";

        System.out.println(
                "Equals ignoring case: "
                        + name.equalsIgnoreCase(name3)
        );


        // =====================================================
        // 11. isEmpty()
        // =====================================================
        // true if String length is 0.

        String emptyText = "";

        System.out.println(
                "Is empty: "
                        + emptyText.isEmpty()
        );


        // =====================================================
        // 12. isBlank()
        // =====================================================
        // true if String is empty OR contains only whitespace.

        String blankText = "   ";

        System.out.println(
                "Is blank: "
                        + blankText.isBlank()
        );


        // =====================================================
        // 13. trim()
        // =====================================================
        // Removes leading and trailing basic whitespace.

        String text = "   Hello Java   ";

        System.out.println(
                "Trimmed: '"
                        + text.trim()
                        + "'"
        );


        // =====================================================
        // 14. strip()
        // =====================================================
        // Modern alternative to trim().
        // Better Unicode whitespace handling.

        System.out.println(
                "Stripped: '"
                        + text.strip()
                        + "'"
        );


        // =====================================================
        // 15. replace()
        // =====================================================
        // Replaces characters/text.

        String message = "Hello Java";

        System.out.println(
                message.replace(
                        "Java",
                        "Spring"
                )
        );


        // =====================================================
        // 16. replaceFirst()
        // =====================================================

        String numbers = "123-456-789";

        System.out.println(
                numbers.replaceFirst(
                        "-",
                        ":"
                )
        );


        // =====================================================
        // 17. replaceAll()
        // =====================================================
        // Uses REGEX (regular expression).

        String phone = "123-456-789";

        System.out.println(
                phone.replaceAll(
                        "-",
                        ""
                )
        );


        // =====================================================
        // 18. substring(start)
        // =====================================================
        // Extracts String from start index to end.

        String language = "JavaBackend";

        System.out.println(
                language.substring(4)
        );


        // =====================================================
        // 19. substring(start, end)
        // =====================================================
        // end index is EXCLUDED.

        System.out.println(
                language.substring(0, 4)
        );


        // =====================================================
        // 20. indexOf()
        // =====================================================
        // Returns position of first occurrence.

        String sentence = "Java is powerful";

        System.out.println(
                "Index of Java: "
                        + sentence.indexOf("Java")
        );

        System.out.println(
                "Index of 'a': "
                        + sentence.indexOf("a")
        );


        // =====================================================
        // 21. lastIndexOf()
        // =====================================================

        System.out.println(
                "Last index of 'a': "
                        + sentence.lastIndexOf("a")
        );


        // =====================================================
        // 22. concat()
        // =====================================================
        // Joins two Strings.

        String firstName = "Rahul";
        String lastName = "Kumar";

        String fullName =
                firstName.concat(" ")
                        .concat(lastName);

        System.out.println(
                "Full name: " + fullName
        );


        // =====================================================
        // 23. join()
        // =====================================================
        // Useful for joining multiple Strings.

        String result =
                String.join(
                        "-",
                        "2026",
                        "08",
                        "09"
                );

        System.out.println(
                "Joined: " + result
        );


        // =====================================================
        // 24. split()
        // =====================================================
        // Splits String into an array.

        String employees =
                "Rahul,Amit,Raj";

        String[] employeeList =
                employees.split(",");

        for (String employee : employeeList) {

            System.out.println(
                    "Employee: " + employee
            );
        }


        // =====================================================
        // 25. toCharArray()
        // =====================================================
        // Converts String into char[].

        char[] characters =
                name.toCharArray();

        for (char character : characters) {

            System.out.println(
                    "Character: " + character
            );
        }


        // =====================================================
        // 26. compareTo()
        // =====================================================
        // Compares Strings lexicographically.

        String a = "Apple";
        String b = "Banana";

        System.out.println(
                "Compare result: "
                        + a.compareTo(b)
        );


        // =====================================================
        // 27. valueOf()
        // =====================================================
        // Converts primitive values into String.

        int age = 25;

        String ageString =
                String.valueOf(age);

        System.out.println(
                "Age as String: " + ageString
        );


        // =====================================================
        // 28. format()
        // =====================================================

        String formatted =
                String.format(
                        "Name: %s, Age: %d",
                        "Rahul",
                        25
                );

        System.out.println(formatted);


        // =====================================================
        // 29. STRING IMMUTABILITY
        // =====================================================

        String city = "Kolkata";

        city.concat(" India");

        // concat() creates a NEW String.
        // Original city is still "Kolkata".

        System.out.println(
                "City: " + city
        );


        // To actually update the variable:

        city = city.concat(" India");

        System.out.println(
                "Updated city: " + city
        );
    }
}
package com.example.accessmodifier;

public class Main {
    public static void main(String[] args) {

        // ==========================================
        // 1. PUBLIC
        // ==========================================

        PublicExample publicExample = new PublicExample();

        // PUBLIC variable
        // We can directly access it.
        System.out.println(publicExample.name);

        // PUBLIC method
        publicExample.display();


        // ==========================================
        // 2. PRIVATE
        // ==========================================

        PrivateExample privateExample = new PrivateExample();

        // ❌ This will NOT work.
        //
        // privateExample.name;
        //
        // Why?
        // name is private inside PrivateExample.
        //
        // Main is a different class.

        // Instead, we use the public getter.
        System.out.println(privateExample.getName());

        // We can also call the public method.
        privateExample.display();


        // ==========================================
        // 3. PROTECTED
        // ==========================================

        ProtectedExample protectedExample =
                new ProtectedExample();

        // Because Main is in the SAME PACKAGE,
        // we can access the protected variable.
        System.out.println(protectedExample.name);

        // We can also call the protected method.
        protectedExample.display();


        // ==========================================
        // 4. DEFAULT
        // ==========================================

        DefaultExample defaultExample =
                new DefaultExample();

        // Main is in the SAME PACKAGE,
        // so we can access default members.
        System.out.println(defaultExample.name);

        defaultExample.display();
    }
}

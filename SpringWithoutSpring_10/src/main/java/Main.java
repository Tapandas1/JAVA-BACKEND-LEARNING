public class Main {

    public static void main(String[] args) {

        // ================================================
        // STEP 1
        // Create Engine manually
        // ================================================

        Engine engine =
                new Engine();


        // ================================================
        // STEP 2
        // Pass Engine to Car
        // ================================================

        Car car =
                new Car(engine);


        // ================================================
        // STEP 3
        // Use Car
        // ================================================

        car.drive();
    }
}
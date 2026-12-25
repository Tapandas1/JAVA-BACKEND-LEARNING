public class Car {

    private Engine engine;


    // =====================================================
    // CONSTRUCTOR INJECTION
    // =====================================================

    /*
       Car needs Engine.

       Engine is therefore a DEPENDENCY of Car.

       Instead of Car creating Engine itself,
       we receive Engine from outside.
    */

    public Car(Engine engine) {

        this.engine = engine;
    }


    public void drive() {

        engine.start();

        System.out.println(
                "Car is driving..."
        );
    }
}
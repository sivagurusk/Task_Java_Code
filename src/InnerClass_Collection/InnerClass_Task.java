package InnerClass_Collection;

class Car {
    String carName = "BMW";

    class Engine {
        String engineType = "Petrol";

        void displayEngine() {
            System.out.println("Engine Type: " + engineType);
        }
    }

    void displayCar() {
        System.out.println("Car Name: " + carName);
    }
}

public class InnerClass_Task {
    public static void main(String[] args) {

        Car car = new Car();

        car.displayCar();

        Car.Engine engine = car.new Engine();

        engine.displayEngine();
    }
}

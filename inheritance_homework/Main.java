package inheritance_homework;

/** Runs checks for all inheritance tasks. */
public class Main {
    public static void main(String[] args) {
        // 1. Single Child object printing both messages
        Child child = new Child();
        child.showBothMessages();

        // 2. Single SubClass object printing both message fields
        SubClass sub = new SubClass();
        sub.printBothMessages();

        // 3. Car and Truck with super(...) and getters/setters
        Truck truck1 = new Truck(1, 'd');
        System.out.println("Truck 1 -> passengers: " + truck1.getPassengerCount()
                + ", engine: " + truck1.getEngineType()
                + ", capacity: " + truck1.getCapacity());

        truck1.setPassengerCount(3);
        truck1.setEngineType('G');
        truck1.setCapacity(5000);
        System.out.println("Truck 1 updated -> passengers: " + truck1.getPassengerCount()
                + ", engine: " + truck1.getEngineType()
                + ", capacity: " + truck1.getCapacity());
    }
}

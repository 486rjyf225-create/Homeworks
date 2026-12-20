package inheritance_homework;

/** Subclass of Car with cargo capacity. */
public class Truck extends Car {
    private int capacity;

    /** Creates a Truck using superclass constructor and default capacity 0. */
    public Truck(int passengerCount, char engineType) {
        super(passengerCount, engineType);
        this.capacity = 0;
    }

    /** Creates a Truck using superclass constructor and specified capacity. */
    public Truck(int passengerCount, char engineType, int capacity) {
        super(passengerCount, engineType);
        setCapacity(capacity);
    }

    public int getCapacity() {
        return capacity;
    }

    /** Sets cargo capacity; negative values are clamped to 0. */
    public void setCapacity(int capacity) {
        this.capacity = Math.max(0, capacity);
    }
}

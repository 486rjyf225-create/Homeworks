package inheritance_homework;

/** Base vehicle class with passenger count and engine type. */
public class Car {
    private int passengerCount;
    private char engineType;

    /** Creates a Car with validated passenger count and engine type. */
    public Car(int passengerCount, char engineType) {
        setPassengerCount(passengerCount);
        setEngineType(engineType);
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    /** Sets passenger count; values less than 2 are clamped to 2. */
    public void setPassengerCount(int passengerCount) {
        this.passengerCount = Math.max(2, passengerCount);
    }

    public char getEngineType() {
        return engineType;
    }

    /** Sets engine type if it is an ASCII letter; otherwise defaults to 'E'. */
    public void setEngineType(char engineType) {
        if ((engineType >= 'a' && engineType <= 'z') || (engineType >= 'A' && engineType <= 'Z')) {
            this.engineType = engineType;
        } else {
            this.engineType = 'E';
        }
    }
}

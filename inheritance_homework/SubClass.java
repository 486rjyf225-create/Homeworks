package inheritance_homework;

/** Subclass with its own message field. */
public class SubClass extends SuperClass {
    String message = "Hello SubClass class";

    /** Prints both superclass and subclass message fields. */
    public void printBothMessages() {
        System.out.println(super.message);
        System.out.println(this.message);
    }
}
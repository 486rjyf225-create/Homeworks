package inheritance_homework;

/** Subclass overriding showMessage(). */
public class Child extends Parent {

    /** Prints child message. */
    @Override
    public void showMessage() {
        System.out.println("Hello Child class");
    }

    /** Prints both parent and child messages using this instance. */
    public void showBothMessages() {
        super.showMessage();
        this.showMessage();
    }
}

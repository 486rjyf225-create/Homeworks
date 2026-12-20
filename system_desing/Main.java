package system_desing;

/** Entry point to demonstrate Book, Library, Student, Course, and Employee. */
public class Main {
    public static void main(String[] args) {
        Book book1 = new Book("Clean Code", "Robert C. Martin", 42.50);
        Book book2 = new Book("Effective Java", "Joshua Bloch", 48.00);
        Book book3 = new Book("Design Patterns", "Erich Gamma", 50.00);
        Book book4 = new Book("Spring in Action", "Craig Walls", 45.00);
        Book book5 = new Book("Domain-Driven Design", "Eric Evans", 55.00);

        Library firstLibrary = new Library("Central Library", 5);
        Library secondLibrary = new Library("Tech Library", 5);

        firstLibrary.addBook(book1);
        firstLibrary.addBook(book2);
        firstLibrary.addBook(book3);

        secondLibrary.addBook(book3);
        secondLibrary.addBook(book4);
        secondLibrary.addBook(book5);

        firstLibrary.showBooks();
        secondLibrary.showBooks();

        Student s1 = new Student("Armen", 1);
        Student s2 = new Student("Ani", 2);
        Student s3 = new Student("David", 3);
        Student s4 = new Student("Nare", 4);
        Student s5 = new Student("Gor", 1);
        Student s6 = new Student("Mariam", 5);

        Course javaCourse = new Course("Java OOP", 5);
        Course dbCourse = new Course("Databases", 5);

        s1.enroll(javaCourse);
        s2.enroll(javaCourse);
        s3.enroll(javaCourse);
        s5.enroll(javaCourse);

        s1.enroll(dbCourse);
        s4.enroll(dbCourse);
        s5.enroll(dbCourse);
        s6.enroll(dbCourse);

        javaCourse.showStudents();
        dbCourse.showStudents();

        Employee emp1 = new Employee("Lilit");
        Employee emp2 = new Employee("Tigran", 1500.0);
        emp1.printInfo();
        emp2.printInfo();
    }
}

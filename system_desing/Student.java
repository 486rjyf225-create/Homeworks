package system_desing;

/** Represents a student who can enroll in courses. */
public class Student {
    private String name;
    private int id;

    /** Creates a Student with name and ID. */
    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    /** Enrolls this student into the given course. */
    public void enroll(Course course) {
        if (course == null) {
            return;
        }
        if (course.addStudent(this)) {
            System.out.println(name + " (ID: " + id + ") enrolled in " + course.getCourseName());
        }
    }

    @Override
    public String toString() {
        return "Student{name='" + name + "', id=" + id + "}";
    }
}

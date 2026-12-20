package system_desing;

/** Represents a course with a name, capacity, and enrolled students. */
public class Course {
    private String courseName;
    private int capacity;
    private Student[] enrolledStudents;
    private int enrolledCount;

    /** Creates a Course with a name and maximum capacity. */
    public Course(String courseName, int capacity) {
        this.courseName = courseName;
        this.capacity = capacity;
        this.enrolledStudents = new Student[capacity];
        this.enrolledCount = 0;
    }

    public String getCourseName() {
        return courseName;
    }

    /** Enrolls a student if capacity allows and no duplicate student ID exists. */
    boolean addStudent(Student student) {
        if (student == null) {
            return false;
        }
        if (enrolledCount >= capacity) {
            System.out.println("Course is full: " + courseName);
            return false;
        }
        for (int i = 0; i < enrolledCount; i++) {
            if (enrolledStudents[i].getId() == student.getId()) {
                System.out.println("Duplicate ID " + student.getId() + " in course " + courseName);
                return false;
            }
        }
        enrolledStudents[enrolledCount++] = student;
        return true;
    }

    /** Prints enrolled students for the course. */
    public void showStudents() {
        System.out.println("Enrolled in " + courseName + ":");
        for (int i = 0; i < enrolledCount; i++) {
            System.out.println("  " + enrolledStudents[i]);
        }
    }
}

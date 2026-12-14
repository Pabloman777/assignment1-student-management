import java.util.Locale;

/**
 * Represents a course that holds a fixed-size array of enrolled students.
 * Composition: a Course "has" Student objects stored in its private array.
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * Creates a course with room for {@code size} students.
     */
    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name cannot be empty");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor cannot be empty");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Course size must be positive, got " + size);
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCapacity() {
        return students.length;
    }

    /**
     * Places a student at the given seat (array index).
     * Rejects null students, out-of-range indexes and already occupied seats.
     */
    public void addStudent(Student s, int index) {
        if (s == null) {
            throw new IllegalArgumentException("Student cannot be null");
        }
        if (index < 0 || index >= students.length) {
            throw new IndexOutOfBoundsException(
                    "Index " + index + " is outside the course size 0.." + (students.length - 1));
        }
        if (students[index] != null) {
            throw new IllegalStateException(
                    "Seat " + index + " is already taken by " + students[index].getName());
        }
        students[index] = s;
    }

    /**
     * Number of seats that currently hold a student.
     */
    public int getEnrolledCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    /**
     * Average GPA of enrolled students; empty seats are skipped. Returns 0.0 if nobody is enrolled.
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * Student with the most earned credits, or null if the course is empty.
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(Locale.US, "Course: %s | Instructor: %s | Enrolled: %d/%d | Average GPA: %.2f%n",
                courseName, instructor, getEnrolledCount(), students.length, courseAverageGPA()));
        for (int i = 0; i < students.length; i++) {
            sb.append(String.format("  [%d] %s%n", i, students[i] == null ? "(empty)" : students[i]));
        }
        return sb.toString();
    }
}

import java.util.Locale;

/**
 * Driver program for the Student Management System.
 * Part 1: creates students, updates them, and enrolls them in a course.
 * Part 2: processes an array of students with static helper methods.
 */
public class Main {

    public static void main(String[] args) {
        printHeader("PART 1: Creating and updating students");

        Student[] students = {
                new Student("Aruzhan Bekova", "S1001", "Computer Science"),
                new Student("Daniyar Seitkali", "S1002", "Software Engineering"),
                new Student("Madina Nurlanova", "S1003", "Information Systems"),
                new Student("Timur Akhmetov", "S1004", "Cybersecurity"),
                new Student("Aigerim Zhumabek", "S1005", "Data Science"),
                new Student("Nursultan Omarov", "S1006", "Computer Science")
        };

        System.out.println("Newly created student (GPA and credits start at zero):");
        System.out.println("  " + students[0]);

        // Parallel arrays with the new GPA and earned credits for each student.
        double[] newGpas = {3.80, 3.20, 3.95, 2.75, 3.50, 3.10};
        int[] earnedCredits = {60, 45, 90, 30, 75, 52};

        for (int i = 0; i < students.length; i++) {
            students[i].updateGPA(newGpas[i]);
            students[i].addCredits(earnedCredits[i]);
        }
        students[3].addCredits(15);      // a second semester for Timur
        students[1].setMajor("Computer Engineering");

        System.out.println();
        System.out.println("After updating GPAs and credits:");
        for (Student s : students) {
            System.out.println("  " + s);
        }

        printHeader("Error handling (invalid data is rejected)");
        try {
            students[0].updateGPA(4.7);
        } catch (IllegalArgumentException e) {
            System.out.println("  Rejected GPA update: " + e.getMessage());
        }
        try {
            students[0].addCredits(-5);
        } catch (IllegalArgumentException e) {
            System.out.println("  Rejected credit change: " + e.getMessage());
        }
        try {
            new Student("", "S1999", "Physics");
        } catch (IllegalArgumentException e) {
            System.out.println("  Rejected new student: " + e.getMessage());
        }

        printHeader("Course enrollment");
        Course course = new Course("Object-Oriented Programming", "Dr. Sarsenbayev", 6);
        for (int i = 0; i < 5; i++) {
            course.addStudent(students[i], i);
        }

        try {
            course.addStudent(students[5], 10);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("  Rejected enrollment: " + e.getMessage());
        }
        try {
            course.addStudent(students[5], 0);
        } catch (IllegalStateException e) {
            System.out.println("  Rejected enrollment: " + e.getMessage());
        }
        System.out.println();

        System.out.print(course);
        System.out.println();
        System.out.println("Highest-credit student: " + course.highestCreditStudent());
        System.out.printf(Locale.US, "Course average GPA: %.2f%n", course.courseAverageGPA());

        printHeader("PART 2: Student array processing (" + students.length + " students)");
        System.out.println("Top GPA student:   " + getTopStudent(students));
        System.out.println("Honors students:   " + countHonors(students) + " (GPA >= " + Student.HONORS_GPA + ")");
        System.out.println("Total credits:     " + totalCredits(students));
    }

    /**
     * Returns the student with the highest GPA, or null for an empty array.
     */
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Counts students whose GPA qualifies for honors.
     */
    public static int countHonors(Student[] arr) {
        int count = 0;
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Sums the credits earned by all students in the array.
     */
    public static int totalCredits(Student[] arr) {
        int total = 0;
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    private static void printHeader(String title) {
        System.out.println();
        System.out.println("==================================================");
        System.out.println(" " + title);
        System.out.println("==================================================");
    }
}

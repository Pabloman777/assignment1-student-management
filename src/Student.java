import java.util.Locale;

/**
 * Represents a university student with basic academic information.
 * All fields are private; state changes go through validated setters.
 */
public final class Student {

    public static final double MIN_GPA = 0.0;
    public static final double MAX_GPA = 4.0;
    public static final double HONORS_GPA = 3.5;

    private String name;
    private String id;
    private String major;
    private double gpa;
    private int credits;

    /**
     * Creates a student with no GPA and no earned credits yet.
     */
    public Student(String name, String id, String major) {
        setName(name);
        setId(id);
        setMajor(major);
        this.gpa = 0.0;
        this.credits = 0;
    }

    // ---------- Getters ----------

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public String getMajor() {
        return major;
    }

    public double getGpa() {
        return gpa;
    }

    public int getCredits() {
        return credits;
    }

    // ---------- Setters (with validation) ----------

    public void setName(String name) {
        this.name = requireText(name, "Name");
    }

    public void setId(String id) {
        this.id = requireText(id, "ID");
    }

    public void setMajor(String major) {
        this.major = requireText(major, "Major");
    }

    public void setGpa(double gpa) {
        if (gpa < MIN_GPA || gpa > MAX_GPA) {
            throw new IllegalArgumentException(
                    "GPA must be between " + MIN_GPA + " and " + MAX_GPA + ", got " + gpa);
        }
        this.gpa = gpa;
    }

    public void setCredits(int credits) {
        if (credits < 0) {
            throw new IllegalArgumentException("Credits cannot be negative, got " + credits);
        }
        this.credits = credits;
    }

    // ---------- Utility methods ----------

    /**
     * Adds newly earned credits to the student's total.
     */
    public void addCredits(int c) {
        if (c <= 0) {
            throw new IllegalArgumentException("Credits to add must be positive, got " + c);
        }
        credits += c;
    }

    /**
     * Replaces the current GPA with a new value (validated by setGpa).
     */
    public void updateGPA(double newGPA) {
        setGpa(newGPA);
    }

    /**
     * A student is on the honors list when their GPA is at least 3.5.
     */
    public boolean isHonors() {
        return gpa >= HONORS_GPA;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "Student[id=%s, name=%s, major=%s, gpa=%.2f, credits=%d, honors=%s]",
                id, name, major, gpa, credits, isHonors() ? "yes" : "no");
    }

    private static String requireText(String value, String fieldName) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty");
        }
        return value.trim();
    }
}

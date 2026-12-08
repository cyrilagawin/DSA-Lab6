import java.util.Locale;

/**
 * One record stored in the list. Identity is the student id.
 */
public class Student {
    private final String id;
    private String name;
    private double grade;

    public Student(String id, String name, double grade) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("id must not be blank");
        }
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.grade = grade;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("name must not be blank");
        }
        this.name = name.trim();
    }

    public double getGrade() {
        return grade;
    }

    public void setGrade(double grade) {
        this.grade = grade;
    }

    @Override
    public String toString() {
        return String.format(Locale.US, "%-6s %-20s %6.2f", id, name, grade);
    }
}

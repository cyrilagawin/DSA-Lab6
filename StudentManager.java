import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Locale;

/**
 * Manages Student objects inside a java.util.ArrayList<Student>.
 * The pseudocode we traced is exactly what ArrayList does internally.
 */
public class StudentManager {
    private final ArrayList<Student> students = new ArrayList<>();

    /** Appends a student. Null and duplicate ids are reported and ignored. */
    public void addStudent(Student s) {
        if (s == null) {
            System.out.println("addStudent: null student ignored");
            return;
        }
        if (findById(s.getId()) != null) {
            System.out.println("addStudent: duplicate id " + s.getId() + " ignored");
            return;
        }
        students.add(s);
    }

    /** Linear scan; returns null when not found. */
    public Student findById(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    /** Finds the student and mutates the shared object. */
    public void updateGrade(String id, double grade) {
        Student s = findById(id);
        if (s == null) {
            System.out.println("updateGrade: no student with id " + id);
            return;
        }
        s.setGrade(grade);
    }

    /** Index-based removal; returns immediately after the shift. */
    public void removeById(String id) {
        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                students.remove(i);
                return;
            }
        }
        System.out.println("removeById: no student with id " + id);
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("(no students)");
            return;
        }
        System.out.println(String.format(Locale.US, "%-6s %-20s %6s", "ID", "NAME", "GRADE"));
        for (Student s : students) {
            System.out.println(s);
        }
    }

    /** Compact one-line picture of the backing list, for the report. */
    public void visualize() {
        StringBuilder sb = new StringBuilder("ArrayList<Student> [");
        for (int i = 0; i < students.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Student s = students.get(i);
            sb.append("Student ").append(s.getName())
              .append(" | ").append(formatGrade(s.getGrade()));
        }
        sb.append("]");
        System.out.println(sb);
    }

    /** Ascending by name, case-insensitive. */
    public void sortByName() {
        Collections.sort(students,
                Comparator.comparing(Student::getName, String.CASE_INSENSITIVE_ORDER));
    }

    /** Descending by grade (highest first). */
    public void sortByGrade() {
        Collections.sort(students,
                Comparator.comparingDouble(Student::getGrade).reversed());
    }

    public int size() {
        return students.size();
    }
    
    public Student getAt(int index) {
        return students.get(index);
    }

    private static String formatGrade(double grade) {
        if (grade == Math.rint(grade)) {
            return String.valueOf((long) grade);
        }
        return String.format(Locale.US, "%.1f", grade);
    }
}

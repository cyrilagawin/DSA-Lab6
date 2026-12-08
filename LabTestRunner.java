/**
 * Automated assertion-based test suite and manual trace generator for Lab 6.
 * Run with: java -ea LabTestRunner
 */
public class LabTestRunner {
    public static void main(String[] args) {
        // Ensure assertions (-ea) are enabled
        boolean assertionsEnabled = false;
        assert assertionsEnabled = true;
        if (!assertionsEnabled) {
            throw new IllegalStateException("Run with assertions enabled: java -ea StudentManagerTest");
        }

        System.out.println("====================================================");
        System.out.println(" LAB 6: StudentManager Automated Test & Trace Run");
        System.out.println("====================================================\n");

        StudentManager manager = new StudentManager();

        // 1. Add several students
        System.out.println("[Step 1] Adding Ana (90), Ben (85), Cara (95)...");
        manager.addStudent(new Student("S01", "Ana", 90.0));
        manager.addStudent(new Student("S02", "Ben", 85.0));
        manager.addStudent(new Student("S03", "Cara", 95.0));
        assert manager.size() == 3 : "Expected size 3 after adding 3 students";
        manager.visualize();
        System.out.println();

        // 2. Duplicate & null validation edge cases
        System.out.println("[Step 2] Testing duplicate ID (S01) and null student...");
        manager.addStudent(new Student("S01", "Duplicate Ana", 75.0));
        manager.addStudent(null);
        assert manager.size() == 3 : "Size must remain 3 after duplicate/null rejection";
        manager.visualize();
        System.out.println();

        // 3. Find existing and missing IDs
        System.out.println("[Step 3] Finding existing ID (S02) and missing ID (S99)...");
        Student found = manager.findById("S02");
        assert found != null && found.getName().equals("Ben") : "Expected to find Ben for S02";
        Student missing = manager.findById("S99");
        assert missing == null : "Expected null for missing ID S99";
        Student nullLookup = manager.findById(null);
        assert nullLookup == null : "Expected null for null ID lookup";
        System.out.println("Found S02 -> " + found);
        System.out.println("Found S99 -> " + missing);
        System.out.println();

        // 4. Update existing and missing records
        System.out.println("[Step 4] Updating S02 grade to 92.0 and attempting S99...");
        manager.updateGrade("S02", 92.0);
        assert Math.abs(manager.findById("S02").getGrade() - 92.0) < 1e-6 : "Expected Ben's grade to be 92.0";
        manager.updateGrade("S99", 88.0);
        manager.visualize();
        System.out.println();

        // 5. Remove existing and missing records
        System.out.println("[Step 5] Removing S01 (Ana) and attempting S99...");
        manager.removeById("S01");
        assert manager.size() == 2 : "Expected size 2 after removing S01";
        assert manager.findById("S01") == null : "S01 should no longer exist";
        assert manager.getAt(0).getId().equals("S02") : "Ben should shift to index 0";
        manager.removeById("S99");
        manager.visualize();
        System.out.println();

        // 6. Add equal grades and test sorting by grade & name
        System.out.println("[Step 6] Adding Dan (92.0) and Eve (95.0) for equal-grade & name sort...");
        manager.addStudent(new Student("S04", "Dan", 92.0));
        manager.addStudent(new Student("S05", "Eve", 95.0));
        assert manager.size() == 4 : "Expected size 4";

        System.out.println("-- Sorted by Grade (Descending) --");
        manager.sortByGrade();
        assert manager.getAt(0).getGrade() == 95.0 : "First element should have grade 95.0";
        assert manager.getAt(1).getGrade() == 95.0 : "Second element should have grade 95.0";
        assert manager.getAt(2).getGrade() == 92.0 : "Third element should have grade 92.0";
        assert manager.getAt(3).getGrade() == 92.0 : "Fourth element should have grade 92.0";
        manager.visualize();
        manager.displayAll();
        System.out.println();

        System.out.println("-- Sorted by Name (Ascending, Case-Insensitive) --");
        manager.sortByName();
        assert manager.getAt(0).getName().equals("Ben") : "Index 0 should be Ben";
        assert manager.getAt(1).getName().equals("Cara") : "Index 1 should be Cara";
        assert manager.getAt(2).getName().equals("Dan") : "Index 2 should be Dan";
        assert manager.getAt(3).getName().equals("Eve") : "Index 3 should be Eve";
        manager.visualize();
        manager.displayAll();
        System.out.println();

        // 7. Student constructor validation check
        System.out.println("[Step 7] Verifying Student blank-field validation...");
        boolean threwOnBlankId = false;
        try {
            new Student("   ", "Valid Name", 85.0);
        } catch (IllegalArgumentException e) {
            threwOnBlankId = true;
        }
        assert threwOnBlankId : "Expected IllegalArgumentException for blank id";

        System.out.println("====================================================");
        System.out.println(" ALL LAB 6 ASSERTIONS PASSED SUCCESSFULLY!");
        System.out.println("====================================================");
    }
}

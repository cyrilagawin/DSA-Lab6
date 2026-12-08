import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();

        try (Scanner in = new Scanner(System.in)) {
            boolean running = true;
            while (running) {
                printMenu();
                int choice = readInt(in, "Choose an option: ");

                switch (choice) {
                    case 1:
                        addStudent(manager, in);
                        break;
                    case 2:
                        findStudent(manager, in);
                        break;
                    case 3:
                        updateGrade(manager, in);
                        break;
                    case 4:
                        removeStudent(manager, in);
                        break;
                    case 5:
                        manager.displayAll();
                        break;
                    case 6:
                        manager.sortByName();
                        System.out.println("Sorted by name.");
                        manager.displayAll();
                        break;
                    case 7:
                        manager.sortByGrade();
                        System.out.println("Sorted by grade (highest first).");
                        manager.displayAll();
                        break;
                    case 8:
                        manager.visualize();
                        break;
                    case 0:
                        running = false;
                        System.out.println("Goodbye.");
                        break;
                    default:
                        System.out.println("Invalid option. Enter 0-8.");
                }

                if (running) {
                    System.out.println();
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println("=== Student Manager ===");
        System.out.println("1) Add student");
        System.out.println("2) Find by ID");
        System.out.println("3) Update grade");
        System.out.println("4) Remove by ID");
        System.out.println("5) Display all");
        System.out.println("6) Sort by name");
        System.out.println("7) Sort by grade (descending)");
        System.out.println("8) Visualize list");
        System.out.println("0) Exit");
    }

    private static void addStudent(StudentManager manager, Scanner in) {
        String id = readText(in, "ID: ");
        if (manager.findById(id) != null) {
            System.out.println("A student with id " + id + " already exists.");
            return;
        }
        String name = readText(in, "Name: ");
        double grade = readDouble(in, "Grade: ");
        manager.addStudent(new Student(id, name, grade));
        System.out.println("Student added.");
    }

    private static void findStudent(StudentManager manager, Scanner in) {
        String id = readText(in, "ID: ");
        Student s = manager.findById(id);
        if (s == null) {
            System.out.println("No student with id " + id + ".");
        } else {
            System.out.println(s);
        }
    }

    private static void updateGrade(StudentManager manager, Scanner in) {
        String id = readText(in, "ID: ");
        if (manager.findById(id) == null) {
            System.out.println("No student with id " + id + ".");
            return;
        }
        double grade = readDouble(in, "New grade: ");
        manager.updateGrade(id, grade);
        System.out.println("Grade updated.");
    }

    private static void removeStudent(StudentManager manager, Scanner in) {
        String id = readText(in, "ID: ");
        if (manager.findById(id) == null) {
            System.out.println("No student with id " + id + ".");
            return;
        }
        manager.removeById(id);
        System.out.println("Student removed.");
    }

    private static String readText(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
            System.out.println("Input must not be blank.");
        }
    }

    private static int readInt(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static double readDouble(Scanner in, String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = in.nextLine().trim();
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Enter a number (e.g. 91.5).");
            }
        }
    }
}

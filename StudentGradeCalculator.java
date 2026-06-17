import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * ╔══════════════════════════════════════════╗
 *  STUDENT GRADE CALCULATOR
 *  Java Console Application | DecodeLabs Project 2
 * ╚══════════════════════════════════════════╝
 *
 * Features:
 *  - Interactive subject entry (Dynamic count)
 *  - Score validation (0 - 100)
 *  - Calculates Total Marks & Average Percentage
 *  - Assigns Letter Grade & Grade Point Average (GPA)
 *  - Premium tabular console report output
 */
public class StudentGradeCalculator {

    // Helper class to store details of each subject
    static class Subject {
        String name;
        double marks;

        Subject(String name, double marks) {
            this.name = name;
            this.marks = marks;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        printBanner();

        int numSubjects = getPositiveIntegerInput(scanner, "Enter the number of subjects: ");
        List<Subject> subjects = new ArrayList<>();

        System.out.println("\n  📝 Please enter details for each subject:\n");
        for (int i = 1; i <= numSubjects; i++) {
            System.out.printf("  Subject %d name (e.g. Math): ", i);
            String name = scanner.nextLine().trim();
            if (name.isEmpty()) {
                name = "Subject " + i;
            }

            double marks = getValidMarks(scanner, "  Enter marks obtained in " + name + " (0 - 100): ");
            subjects.add(new Subject(name, marks));
            System.out.println();
        }

        // Calculate statistics
        double totalMarks = 0;
        for (Subject sub : subjects) {
            totalMarks += sub.marks;
        }

        double maxPossibleMarks = numSubjects * 100;
        double averagePercentage = (totalMarks / maxPossibleMarks) * 100;
        String letterGrade = calculateGrade(averagePercentage);
        double gpa = calculateGPA(averagePercentage);

        // Display results
        printReport(subjects, totalMarks, maxPossibleMarks, averagePercentage, letterGrade, gpa);

        scanner.close();
    }

    // ── Validation and Input Helpers ─────────────────────────────────────────

    private static int getPositiveIntegerInput(Scanner scanner, String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value <= 0) {
                    System.out.println("  ⚠️  Please enter a number greater than 0.\n");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Invalid entry. Please enter a valid whole number.\n");
            }
        }
    }

    private static double getValidMarks(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                double marks = Double.parseDouble(input);
                if (marks < 0 || marks > 100) {
                    System.out.println("  ⚠️  Marks must be between 0 and 100.");
                    continue;
                }
                return marks;
            } catch (NumberFormatException e) {
                System.out.println("  ⚠️  Invalid input. Please enter a valid numeric score.");
            }
        }
    }

    // ── Grading Rules ────────────────────────────────────────────────────────

    private static String calculateGrade(double percentage) {
        if (percentage >= 90) return "A+ (Outstanding)";
        if (percentage >= 80) return "A  (Excellent)";
        if (percentage >= 70) return "B  (Very Good)";
        if (percentage >= 60) return "C  (Good)";
        if (percentage >= 50) return "D  (Satisfactory)";
        return "F (Fail)";
    }

    private static double calculateGPA(double percentage) {
        if (percentage >= 90) return 4.0;
        if (percentage >= 80) return 3.5;
        if (percentage >= 70) return 3.0;
        if (percentage >= 60) return 2.5;
        if (percentage >= 50) return 2.0;
        return 0.0;
    }

    // ── Presentation/UI ──────────────────────────────────────────────────────

    private static void printBanner() {
        System.out.println();
        System.out.println("  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║         📊  STUDENT GRADE CALCULATOR  📊       ║");
        System.out.println("  ║──────────────────────────────────────────────║");
        System.out.println("  ║ Calculate overall scores, percentage & grade ║");
        System.out.println("  ╚══════════════════════════════════════════════╝");
        System.out.println();
    }

    private static void printReport(List<Subject> subjects, double total, double max, double pct, String grade, double gpa) {
        System.out.println("\n  ╔══════════════════════════════════════════════╗");
        System.out.println("  ║                🎓 REPORT CARD 🎓             ║");
        System.out.println("  ╠══════════════════════════════════════════════╣");
        System.out.printf ("  ║ %-25s | %-16s ║%n", "SUBJECT", "MARKS (Out of 100)");
        System.out.println("  ╠───────────────────────────┼──────────────────╣");
        
        for (Subject sub : subjects) {
            System.out.printf("  ║ %-25s | %-16.1f ║%n", sub.name, sub.marks);
        }
        
        System.out.println("  ╠═══════════════════════════╧══════════════════╣");
        System.out.printf ("  ║ Total Marks        : %.1f / %.1f%n", total, max);
        System.out.printf ("  ║ Average Percentage : %.2f%%%n", pct);
        System.out.printf ("  ║ Final Grade        : %s%n", grade);
        System.out.printf ("  ║ GPA                : %.2f / 4.00%n", gpa);
        
        // Final Remarks
        System.out.print("  ║ Status             : ");
        if (grade.startsWith("F")) {
            System.out.println("❌ Needs Improvement                       ║");
        } else {
            System.out.println("✅ Passed successfully!                    ║");
        }
        System.out.println("  ╚══════════════════════════════════════════════╝\n");
    }
}

// Class name MarksAnalysis
public class MarksAnalysis {
        public static void main(String[] args) {

        // Array to store marks of 5 students
        int[] marks = {85, 42, 76, 90, 55};

        // Variable to store total marks
        int total = 0;

        System.out.println("Marks of students:");
        // Loop through array (for loop)
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);

            // Condition: check pass or fail
            if (marks[i] >= 50) {
                System.out.println("  Result: Pass");
            } else {
                System.out.println("  Result: Fail");
            }

            // Add to total
            total += marks[i];
        }

        // Calculate average
        double average = (double) total / marks.length;
        System.out.println("\nTotal marks = " + total);
        System.out.println("Average marks = " + average);

        // Another loop for finding highest mark
        int highest = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > highest) {
                highest = marks[i];
            }
        }
        System.out.println("Highest mark = " + highest);
    }
}
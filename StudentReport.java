
import java.util.Scanner;
    public class StudentReport {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            int[] marks = new int[8];
            int passCount = 0;
            int failCount = 0;

            System.out.println("Enter marks for 8 students:");

            for (int i = 0; i < 8; i++) {
                marks[i] = input.nextInt();

                if (marks[i] >= 50) {
                    System.out.println("Student " + (i + 1) + ": Pass");
                    passCount++;
                } else {
                    System.out.println("Student " + (i + 1) + ": Fail");
                    failCount++;
                }
            }

            System.out.println("Total Passed: " + passCount);
            System.out.println("Total Failed: " + failCount);
        }
    }

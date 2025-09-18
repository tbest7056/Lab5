
import java.util.Scanner;
public class DuplicateFinder {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] numbers = new int[8];
        System.out.println("Enter 8 numbers:");
        for (int i = 0; i < 8; i++) {
            numbers[i] = input.nextInt();
        }
        System.out.println("Duplicates:");
        for (int i = 0; i < 8; i++) {
            for (int j = i + 1; j < 8; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println(numbers[i]);
                    break;
                }
            }
        }
    }
}
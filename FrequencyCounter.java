import java.util.Scanner;
    public class FrequencyCounter {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int[] numbers = new int[10];
            int[] frequency = new int[5];
            System.out.println("Enter 10 integers between 1 and 5:");
            for (int i = 0; i < numbers.length; i++) {
                int input = scanner.nextInt();
                if (input >= 1 && input <= 5) {
                    numbers[i] = input;
                    frequency[input - 1]++;
                } else {
                    System.out.println("Invalid input. Please enter a number between 1 and 5.");
                    i--;
                }
            }
            System.out.println("Frequency of numbers:");
            for (int i = 0; i < frequency.length; i++) {
                System.out.println((i + 1) + " appears " + frequency[i] + " times");
            }
        }
    }

import java.util.Scanner;

public class coding {
    public class PrimeNumberArray {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);
            int[] numbers = new int[10];
            System.out.println("Enter 10 integers:");
            for (int i = 0; i < numbers.length; i++) {
                numbers[i] = scanner.nextInt();
            }
            System.out.println("Prime numbers:");
            for (int num : numbers) {
                if (isPrime(num)) {
                    System.out.println(num);
                }
            }
        }
        public static boolean isPrime(int n) {
            if (n <= 1) return false;
            if (n == 2) return true;
            if (n % 2 == 0) return false;

            for (int i = 3; i <= Math.sqrt(n); i += 2) {
                if (n % i == 0) return false;
            }
            return true;
        }
    }
}


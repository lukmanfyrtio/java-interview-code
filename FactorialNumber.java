import java.util.Scanner;

public class FactorialNumber {
    public static void main(String[] args) {
        int factorial = 1;
        Scanner scanner = new Scanner(System.in);
        System.out.print("input number:");
        int number = scanner.nextInt();
        for (int i = 1; i <= number; i++) {
            factorial = factorial * i;
        }
        System.out.println(factorial);
        scanner.close();
    }
}

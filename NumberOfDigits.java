import java.util.Scanner;

public class NumberOfDigits {

    public static void main(String[] args) {
        int a = 0;
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input your number: ");
        int num = scanner.nextInt();

        if (num < 0) {
            num = num * -1;
        } else if (num == 0) {
            num = 1;
        }

        while (num > 0) {
            num /= 10;
            a++;
        }
        System.out.println(a);
    }
}
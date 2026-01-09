import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Input your number: ");
        int number = scanner.nextInt();
        int reserved=0;
        while (number!=0) {
            int lastdigit=number%10;
            reserved=reserved*10+lastdigit;
            number/=10;  
        }

        System.out.println("reserved "+reserved+" number:"+number);
    }
}

import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.print("input your number:");
        int num=scanner.nextInt();
        int sum=0;
        while (num!=0) {
            int lastdigit=num%10;
            sum+=lastdigit;
            num/=10;
        }

        System.out.println(sum);
    }
}

import java.util.Scanner;

public class Fibbonci {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input your number:");
        int number=scanner.nextInt();

        int first=0,second=1,next;
        for (int i = 0; i <= number; i++) {
            System.out.print(first+" ");
            next=first+second;
            first=second;
            second=next;
        }
        scanner.close();
    }
}

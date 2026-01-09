import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input a number");
        int number=scanner.nextInt();
        if(isPrime(number)){
            System.out.println("is prime number");
        }else{
            System.out.println("is not prime number");
        }
        scanner.close();
    }

    private static boolean isPrime(int number){
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if(number%i==0){
                return false;
            }
        }

        return true;
    }
}

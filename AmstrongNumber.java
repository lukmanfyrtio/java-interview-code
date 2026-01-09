public class AmstrongNumber {
    public static void main(String[] args) {
        int number = 123;
        int length = String.valueOf(number).length();
        int sum = 0;
        while (number != 0) {
            int lastdigit = number % 10;
            sum += Math.pow(lastdigit, length);
            number /= 10;
        }
        System.out.println(String.format("sum %d", sum));
    }

}

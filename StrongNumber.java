package whileLoop;

public class StrongNumber {
    public static void main(String[] args) {

        int num = 145;
        int sum = 0;

        while (num > 0) {

            int lastd = num % 10;

            int fact = 1;

            // Calculate factorial
            for (int i = 1; i <= lastd; i++) {
                fact = fact * i;
            }

            // Add factorial into sum
            sum = sum + fact;

            // Remove last digit
            num = num / 10;
        }

        System.out.println("Sum = " + sum);
    }
}
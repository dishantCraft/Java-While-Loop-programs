package whileLoop;

public class HappyNumber {
    public static void main(String[] args) {

        int num = 320;
        int sum = 0;

        while (num != 1 && num != 4) {

            while (num > 0) {
                int lastd = num % 10;
                sum = sum + (lastd * lastd);
                num = num / 10;
            }

            num = sum;
            sum = 0;
        }

        if (num == 1) {
            System.out.println("Happy Number");
        } else {
            System.out.println("Not a Happy Number");
        }
    }
}
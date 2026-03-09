import java.util.Scanner;

public class ReverseInteger {
    public static int reverse(int num) {
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;        // get last digit
            reversed = reversed * 10 + digit; 
            num = num / 10;              // remove last digit
        }

        return reversed;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        int result = reverse(n);
        System.out.println("Reversed integer: " + result);
    }
}
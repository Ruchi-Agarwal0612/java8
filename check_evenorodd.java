public class check_evenorodd {
    // function to check if a number is even or odd
    public static void checkEvenOrOdd(int number) {
        if (number % 2 == 0) {
            System.out.println(number + " is an even number.");
        } else {
            System.out.println(number + " is an odd number.");
        }
    }
    // call function in main method
    public static void main(String[] args) {
        checkEvenOrOdd(7);
    }
}
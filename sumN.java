public class sumN{
    public static int sumN(int n){
        int sum = 0;
        for(int i = 1; i<=n; i++){
            sum = sum + i;
        }
        return sum;
    }
    public static void main(String[] args) {
        int result = sumN(5);
        System.out.println("The sum of first n natural numbers is: " + result);
    }
}
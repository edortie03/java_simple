public class Recursion {
    public static int factorial (int x) {
        if (x == 0) {
            return 1;
        } else {
            return x * factorial(x - 1);
        }
    }
        public static void main(String[] args) {
            int num = 5; 
            System.out.println(factorial(num));
        }
}
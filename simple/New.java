import java.util.Scanner;
public class New {
    public static int Kick (int n){
        if(n == 0) {
            return 1;
        } else {
            return n * Kick(n - 1);
        }
    } 
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = s.nextInt();

        System.out.println(Kick(num));
    }
}
import java.util.Scanner;
public class Dog {
    public static int mbele (int r) {
        if (r == 0) {
            return 1;
        } else {
            return r * mbele (r - 1);
        }
    }
    public static void main(String[] args) {
        Scanner n = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int num = n.nextInt();
        n.close();

        System.out.println(mbele(num));
    }
}
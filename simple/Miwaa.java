import java.util.Scanner;
public class Miwaa {
    public static int kill (int n){
    if (n == 0){
        return 1;
    } else {
        return n * kill(n - 1);
    }
}
public static void main(String[] args){
    Scanner h = new Scanner(System.in);

    System.out.println("Enter the number: ");
    int num = h.nextInt();
        h.close();
    System.out.println(kill(num));
}
}
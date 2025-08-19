import java.util.Scanner;
public class Clear {
    public static int nom (int a){
        if ( a == 0){
            return 1;
        } else {
            return a * nom(a-1);
        }
    }
    public static void main(String [] args){
        Scanner b = new Scanner(System.in);
        System.out.println("Enter the number: ");
        int num = b.nextInt();

        System.out.println(nom(num));
        b.close();
    }
}
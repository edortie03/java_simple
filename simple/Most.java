nimport java.util.Scanner;
 
public class Most {
    
    public static int mbele (int f){
        if (f ==0 ) {
            return 1;
        } else {
            return f * mbele(f - 1);
        }
    }
    public static void main(String[] args) {
        Scanner x = new Scanner(System.in);

        System.out.println("Enter the number: ");
        int number = x.nextInt();
        x.close();
         
        System.out.println(mbele(number));
    }
}
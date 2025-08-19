import java.util.Scanner;
public class Febo {
    public static double Fibon(double a){
        if(a==0){
            return 0;
        } else if (a==1){
            return 1;
        } else {
            return Fibon(a-1) + Fibon(a-2);
        }
    }
    public static void main(String[] args) {
        Scanner h = new Scanner(System.in);
        System.out.println("Enter number: ");
        int n = h.nextInt(); 
        h.close();
        for(int i= 0; i <= n; i++){
            System.out.print(Fibon(i) + " ");
        }
        
    }
    
}

import java.util.Scanner;
public class Vote {
    public static int fibo(int x){
        if (x==0){
            return 0;
        } else if(x==1) 
            return 1;
        } else {
            return fibo(x-1) + fibo(x-2);
        }
    }
    public static void main(String[] args) {
       Scanner go = new Scanner(System.in);   
       System.out.println("Enter the number: ");
        int n = go.nextInt();
         
        System.out.println("the " + (n + 1) + "th term is: " + fibo(n));

        for (int i = 0; i <= n; i++){
            System.out.print(fibo(i) + " ");
            go.close();
        }

    }
}
public class Clean {
    public static int fibo (int a) {
        if(a==0){
            return 0;
        } else if(a==1) {
            return 1;
        } else {
            return fibo(a -1) + fibo(a - 2);
        }
    }

    public static void main(String[] args) {
        
        for (int n = 0; n <= 10; n++){
            System.out.println(fibo(n));
        }
       
    }
}
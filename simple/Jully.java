
public class Jully {
    public static int Fibon(int a){
        if (a==0){
            return 0;
         
        } else {
            return a * Fibon(a-1) ;
        }
    }
    public static void main(String[] args) {
     
        int d = 5;
       
        System.out.println(Fibon(d));
      
    }
}
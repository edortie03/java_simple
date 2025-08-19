public class Seme2 {
    public static int linear(int[] x, int t) {
        for (int i = 0; i < x.length; i++){
            if (x[i] == t){
                return i;
            } 
        }
        return -1; 
    }
    public static void main(String[] args) {
        int[] x = {1,2,3,4,5,7,8,9,10,45,34,76,87};
        int t = 4;
        int result = linear(x, t);
        if (result == -1){
            System.out.println("null");
        }else {
            System.out.println("index is: " + result);
        }
    }
}
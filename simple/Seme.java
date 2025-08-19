public class Seme {
    public static int liner (int[] y, int tag){
        for (int i = 0; i<y.length; i++){
            if (y[i] == tag){
                return i;
            }
        }
        return-1; 
    }
    public static void main(String[] args) {
        int[] y = {1,2,3,4,5,7,8,80,67,99,20};
        int tag = 20;

        int res = liner(y, tag);
        if(res == -1){
            System.out.println("null");
        } else {
            System.out.println("the index is " + res);
        }
    }
}
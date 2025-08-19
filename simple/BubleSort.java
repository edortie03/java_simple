public class BubleSort {
    public static void main(String[] args){
        int[] b = {0,6,0,2,20,04,63,76,878,89,79,996};

        for (int i = 0; i < b.length - 1; i++){
            for (int j = 0; j < b.length - 1 - i; j++){
                if (b[j] > b[j+1]){
                    int in = b[j];
                    b[j] = b[j+1];
                    b[j+1] = in; 
                }
            }
        }
        for (int num : b ) {
            System.out.println(num);
        }
    }
}
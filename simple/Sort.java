public class Sort {
    public static void main(String[] args) {
        int[] x = {1,3,2,6,8,9,22,56,23,78,99,21,22,32,23,24};

        for(int i = 0; i<x.length - 1; i++){
            for(int j = 0; j<x.length - 1 - i; j++){
                if (x[j] > x[j+1]){
                    int z = x[j];
                    x[j] = x[j+1];
                    x[j+1] = z; 
                }
            }
        }
        System.out.println("sorted array: ");
        for (int num : x){
            System.out.print( " " + num);
        }
    }
}
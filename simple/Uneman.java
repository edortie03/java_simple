public class Uneman {
    public static void main(String[] args) {
        int count = 3;
        int sum = 0;
        while(count < 6){
            if (count % 2 != 0){
               
                    sum += count;
            } 
               count++;
        }
        System.out.println(sum);
    }
}
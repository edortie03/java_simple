public class if5 {
    public static void main(String[] args) {
        int x = 50;
        if (x >= 50) {
            System.out.println("PASS");
        } else {
            System.out.println("FAIL");
        }
        String y = (x >= 50)? "PASS" : "FAIL";
        System.out.println(y);
    }
}
public class Tar {
    public static void main (String[] args) {
        int a = 10; 
        System.out.print(a);
        modify(a);
        System.out.print(a);
    }
    public static void modify (int a) {
        int x = 20;
        System.out.print(" " + x);
    }
}
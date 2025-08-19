public class Overloading  {
    public static void edo (String name ) {
        System.out.println(name);
    }
    public static void edo (int x ) {
        System.out.println(x);
    }
    public static void edo (double d){
        System.out.println(d);
    }
    public static void main(String[] args) {
        edo("John");
        edo(39);
        edo(56.76767676);
    }
 
    }

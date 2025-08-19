public class Example {
    public static void main(String[] args) {
        String x = "Edo";
        String y = " Cooking ";
        String g = " food";
        System.out.println(x.length());
        System.out.println(y.charAt(4));
        System.out.println(g.indexOf('d'));
        System.out.println(y.toUpperCase());
        System.out.println(x.toLowerCase());
        System.out.println(y.trim());
        System.out.println(g.trim());
        System.out.println(y + " with "  .concat(x));
        
    }
}
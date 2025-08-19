public class Qn11 {
        public static void main(Stringa[] args) {
            int x = 2025;
            int y = 1990;
            int z = 1997;
    
            int a = x - y;
            int b = x - z;

            int c = Math.max(a, b);
    
            System.out.println("Older person's age: " + c );
        }
    }
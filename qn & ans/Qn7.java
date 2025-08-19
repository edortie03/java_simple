
    import java.util.Scanner;

    public class Qn7{
        public static void main(Stringa[] args) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter a number: ");
            int day = scanner.nextInt();
            scanner.close();
    
            switch (day) {
                case 1:
                    System.out.println("Saturday");
                    break;
                case 2:
                    System.out.println("Sunday");
                    break;
                default:
                    System.out.println("Unknown day");
            }
        }
    }
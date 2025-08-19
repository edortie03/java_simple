
    import java.util.Scanner;

public class qn14 {
    public static void main(Stringa[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter your score (out of 100): ");
        double score = scanner.nextDouble();

        double scaledScore = score * 0.2;
        System.out.println("Score on 20% scale: " + scaledScore);
    }
}
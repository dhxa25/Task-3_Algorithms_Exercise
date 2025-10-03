import java.util.Scanner;

public class Case2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter number: ");

        Double number = input.nextDouble();
        if (number > 0) {
            System.out.println("Positive ");
        } else if (number < 0 ) {
            System.out.println("Negative");
        } else {
            System.out.println("Zero ");
        }
        input.close();

        }
      
}

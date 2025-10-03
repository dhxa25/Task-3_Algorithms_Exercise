import java.util.Scanner;

public class case3 {
    public static void main(String[] args) throws Exception {

    Scanner input = new Scanner(System.in);
    System.out.println("Enter grade(0-100):");
        int grade = input.nextInt();
        String letterGrade;
        if (grade >= 80 && grade <= 100) {
        letterGrade = "A";
    } else if (grade >= 70 && grade <= 79) {
        letterGrade = "B";
    } else if (grade >= 60 && grade <= 69) {
        letterGrade = "C";
    } else if (grade >= 50 && grade <= 59) {
        letterGrade = "D";        
    } else {
        letterGrade = "F";
    }
   System.out.println("Letter grade:" + letterGrade);
   input.close();
 }
}

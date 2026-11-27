import java.util.Scanner;

public class CalculateGrades {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the marks to determine Grade");
        int marks=sc.nextInt();

        if(marks>=90){
            System.out.println("you got grade A");
        }else if(marks>75){
            System.out.println("you got grade B");
        } else if (marks>60) {
            System.out.println("you got grade C");
        }else if (marks>30){
            System.out.println("you got grade D");
        }else{
            System.out.println("you failed the exam");
        }
    }
}

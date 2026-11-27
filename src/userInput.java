import java.util.Scanner;

public class userInput {
    static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.println("enter two number");
        int num1= sc.nextInt();
        int num2= sc.nextInt();
        int mul=num1*num2;
        System.out.println("multiply of number  =  " + mul);
    }
}

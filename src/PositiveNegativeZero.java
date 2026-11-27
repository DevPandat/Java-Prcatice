import java.util.Scanner;

public class PositiveNegativeZero {
    static void main() {
        Scanner sc = new Scanner(System.in);
        System.out.println("please enter the number");
        int num=sc.nextInt();

        if(num<0) {
            System.out.println("the entered number is negative");
        } else if(num>0){
            System.out.println("the entered number is positive");
        }else{
            System.out.println("the entered number is zero");
        }
    }
}

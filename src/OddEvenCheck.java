import java.util.Scanner;

public class OddEvenCheck {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the you want to check");
        int num=sc.nextInt();

        if(num%2==0){
            System.out.println("number is even");

        }else{
            System.out.println("number is odd");
        }
    }
}

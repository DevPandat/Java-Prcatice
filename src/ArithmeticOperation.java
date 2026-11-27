import java.util.Scanner;

public class ArithmeticOperation {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("Arithemetic Operations");
        System.out.println("Enter first number");
        System.out.println("Enter second number");
        int num1=sc.nextInt();
        int num2=sc.nextInt();

        int sum=num1+num2;
        int sub=num1-num2;
        int mul=num1*num2;
        int div=num1/num2;
        int mod=num1%num2;


    /*    System.out.println("enter operation");
        int opr=sc.nextInt();
        switch(opr) {

            case 1: System.out.println(sum);
                break;
            case 2: System.out.println(sub);
                break;
            case 3: System.out.println(mul);
                break;
            case 4: System.out.println(div);
                break;
            case 5: System.out.println(mod);
                break;
            default:
                System.out.println("invalid");*/




                System.out.println(sum);
                System.out.println(sub);
                System.out.println(mul);
                System.out.println(div);
                System.out.println(mod);








    }
}

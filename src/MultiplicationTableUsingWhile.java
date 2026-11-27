import java.util.Scanner;

public class MultiplicationTableUsingWhile {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number for table you want");
        int num=sc.nextInt();
        tableMultiplication(num);

        }

    public static void tableMultiplication(int num){
    int i=1;
    while(i<=10) {
        System.out.println(num + " * " + i + " = " + (num * i));
        i++;
    }

    }

}

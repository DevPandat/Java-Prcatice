import java.util.Scanner;

public class PrimeNumber {

    public static boolean prime(int num){

        int i=2;
        while (i<num){
            if (num%i==0){
                return false;

            }
            i++;


        }

        return true;
    }

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter number");
        int num = sc.nextInt();
        boolean result=prime(num);
        System.out.println(result);
    }


}

import java.util.Scanner;

public class sumAvergeOfArray {

    static void main(String[] args) {
        int sum = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of an array");
        int size = sc.nextInt();
        System.out.println("array size is " + size);


        //array me mai size tak element dalunga
        int array[] = new int[size];
        for (int i = 0; i<size; i++){
            array[i] = sc.nextInt();

            sum= sum+array[i];
            //System.out.println("the sum of element of array is :-"+sum);

        }
        System.out.println("the sum of element of array is :-" + sum);

        System.out.println("Averge of SumArray");

        int average = sum/size;
        System.out.println(average);

    }


}

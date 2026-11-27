import java.util.Scanner;

public class OccuranceOfElementInArray {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the size of element");
        int size = sc.nextInt();

        int Arr[] = new int[size];
        System.out.println("enter the element of array");

        for (int i = 0; i<size; i++){
            Arr[i] = sc.nextInt();

        }

        System.out.println("enter element to search");
        int element = sc.nextInt();
        System.out.println(" the choosen number is :-" + element);

        int count = 0;
        for (int i=0;i<size;i++){
            if (element==Arr[i]){
                count++;
            }
        }

        System.out.println("time of number repeated :-" + count);


    }
}

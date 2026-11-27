import java.util.Scanner;

public class SortedArray {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of array");
        int size = sc.nextInt();


        int arr[] = new int[size];
        System.out.println("enter element of array");

        for (int i=0;i<size;i++){
            arr[i]=sc.nextInt();
        }


        boolean sorted = true;

        for (int i = 0; i < size - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                sorted = false;
                break;
            }
        }

        if (sorted) {
            System.out.println("Sorted");
        } else {
            System.out.println("Not Sorted");
        }
    }
}

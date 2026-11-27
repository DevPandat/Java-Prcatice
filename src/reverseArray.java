import java.util.Scanner;

public class reverseArray {

    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of element");
        int size = sc.nextInt();
        System.out.println(size);

        int arr[] = new int[size];

        System.out.println("enter the element of array");
        for (int i=0;i<size;i++){
            arr[i]= sc.nextInt();
        }

        for (int i=size-1;i>=0;i--){
            System.out.println(arr[i]);
        }

    }
}

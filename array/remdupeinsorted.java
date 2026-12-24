package array;

import java.util.Scanner;

public class remdupeinsorted {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int up = arr[1];
        for (int i = 1; i < n; i++) {
            if (arr[i] != arr[up - 1]) {
                arr[up] = arr[i];
                up++;
            }
        }

        for (int i = 0; i < up; i++) {
            System.out.print(arr[i] + " ");
        }
        sc.close();
    }
}

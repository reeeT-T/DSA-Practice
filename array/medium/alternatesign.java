package array.medium;

import java.util.Scanner;

public class alternatesign {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int arrf[] = new int[n];
        int e = 0;
        int o = 1;
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                arrf[o] = arr[i];
                o += 2;
            } else {
                arrf[e] = arr[i];
                e += 2;
            }
        }
        for (int i = 0; i < n; i++) {
            System.out.print(arrf[i] + " ");
        }
        sc.close();
    }
}

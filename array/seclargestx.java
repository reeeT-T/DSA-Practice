package array;

import java.util.Scanner;

public class seclargestx {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int lar = arr[0];
        int slar = 0;
        for (int i = 1; i < n; i++) {
            if (arr[i] > lar) {
                slar = lar;
                lar = arr[i];
            }
        }
        System.out.println("S. Largest = " + slar);
        sc.close();
    }
}

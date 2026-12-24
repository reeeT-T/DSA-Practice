package array;

import java.util.Scanner;

public class missingvalue {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int sn = (n * (n + 1)) / 2; // what ideally should be the sum of array if it has all values
        int asum = 0; // hold the actual sum of the array elements
        for (int i = 0; i < n; i++) {
            asum += arr[i];
        }
        System.out.println(sn + " " + asum);
        int e = sn - asum;

        System.out.println("Missing value = " + e);
        sc.close();
    }
}

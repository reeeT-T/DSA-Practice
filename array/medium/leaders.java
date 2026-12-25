package array.medium;

import java.util.Scanner;

public class leaders {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {
                if (arr[i] > arr[j]) {
                    if (j == n - 1) {
                        System.out.print(arr[i] + " ");
                    }
                } else
                    break;
            }
        }
        System.out.print(arr[n - 1] + " ");

        // optimal approach O(n)
        System.out.println();
        int mR = arr[n - 1] - 1;
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] > mR) {
                mR = arr[i];
                System.out.print(arr[i] + " ");
            }
        }
        sc.close();
    }

}

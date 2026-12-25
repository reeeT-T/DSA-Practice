package array;

import java.util.Scanner;

public class intersection {

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array one size");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];
        System.out.println("Enter array one ");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("enter array two size");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];
        System.out.println("Enter array two ");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        int arrf[] = new int[n1 + n2];

        int p = 0;
        int q = 0;
        int r = 0;

        while (p < n1 && q < n2) {
            if (arr1[p] < arr2[q]) {
                p++;
            } else if (arr2[q] < arr1[p]) {
                q++;
            } else {
                if (r == 0 || arr1[p] != arrf[r - 1]) {
                    arrf[r] = arr1[p];
                    r++;
                }
                p++;
                q++;
            }
        }

        for (int i = 0; i < r; i++) {
            System.out.print(arrf[i] + " ");
        }
        sc.close();
    }
}

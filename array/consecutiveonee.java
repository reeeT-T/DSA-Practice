package array;

import java.util.Scanner;

public class consecutiveonee {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int lc = 0; // holds largest group count yet
        int c = 0;
        for (int i = 0; i < n; i++) {

            if (arr[i] == 1) {
                c++;
            } else if (c > lc) {
                lc = c;
                c = 0;
            } else {
                c = 0; // always reset when a 0 is encountered
            }
        }

        System.out.println("Number of consecutive 1s = " + lc);
        sc.close();
    }
}

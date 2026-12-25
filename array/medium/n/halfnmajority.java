package array.medium.n;

import java.util.Scanner;

public class halfnmajority {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter array size");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("Enter array ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int c = 0;
        int e = 0;

        float N = (n / 2);
        for (int i = 0; i < n; i++) {

            if (i == 0 || arr[i] == arr[i - 1]) {
                {
                    c++;
                    if (c > N) {
                        e = i;
                        break;
                    }

                }
            } else
                c = 1;
        }

        if (c <= N) {
            System.out.println("no majority");
        } else
            System.out.println("N/2 Majority element = " + arr[e]);
        sc.close();
    }
}

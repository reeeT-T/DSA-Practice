package array.medium;

import java.util.*;

public class setzero {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter rows and columns:");
        int m = sc.nextInt();
        int n = sc.nextInt();

        int matrix[][] = new int[m][n];
        System.out.println("Enter matrix elements:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
        System.out.println();
        List<List<Integer>> markerList = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                if (matrix[i][j] == 0) {
                    List<Integer> location = new ArrayList<>();
                    location.add(i);
                    location.add(j);
                    markerList.add(location);
                }
            }
        }
        // making 0
        for (int i = 0; i < markerList.size(); i++) {
            int x = markerList.get(i).get(0);
            int y = markerList.get(i).get(1);
            // making columns at row x 0
            for (int k = 0; k < n; k++) {
                matrix[x][k] = 0;
            }
            for (int k = 0; k < m; k++) {// makin rows at y 0
                matrix[k][y] = 0;
            }
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(matrix[i][j] + "  ");
            }
            System.out.println();
        }
        sc.close();
    }

}

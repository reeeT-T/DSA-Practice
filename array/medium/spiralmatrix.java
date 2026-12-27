package array.medium;

import java.util.*;

public class spiralmatrix {

    public List<Integer> Sol(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return new ArrayList<>();
        }
        List<Integer> order = new ArrayList<>();

        int top = 0;
        int bottom = matrix.length - 1;
        int left = 0;
        int right = matrix[0].length - 1;

        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                order.add(matrix[top][i]);
            }
            top++;
            for (int i = top; i <= bottom; i++) {
                order.add(matrix[i][right]);
            }
            right--;
            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    order.add(matrix[bottom][i]);
                }
                bottom--;
            }
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    order.add(matrix[i][left]);
                }
                left++;
            }
        }

        return order;
    }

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

        int top = 0, bottom = n - 1;
        int left = 0, right = m - 1;

        while (top <= bottom && left <= right) {
            // traverse top
            for (int i = left; i <= right; i++) {
                System.out.print(matrix[top][i]);
            }
            top++;
            // traverse right
            for (int i = top; i <= bottom; i++) {
                System.out.print(matrix[i][right]);
            }
            right--;
            // traverse bottom towards left
            if (top <= bottom)
                for (int i = right; i >= left; i--) {
                    System.out.print(matrix[bottom][i]);
                }
            bottom--;
            // traverse left towards top
            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(matrix[i][left]);
                }
                left++;
            }
        }
        spiralmatrix obj = new spiralmatrix();
        List<Integer> result = obj.Sol(matrix);
        System.out.println(result);
        sc.close();
    }
}
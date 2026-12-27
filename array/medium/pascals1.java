package array.medium;

import java.util.*;

public class pascals1 {

    // Returns the first numRows rows of Pascal's Triangle.
    /*
     * public List<List<Integer>> generate(int numRows) {
     * List<List<Integer>> triangle = new ArrayList<>();
     * 
     * // Build each row from top to bottom.
     * for (int row = 0; row < numRows; row++) {
     * List<Integer> current = new ArrayList<>();
     * 
     * // Fill the row with boundary value 1.
     * for (int col = 0; col <= row; col++) {
     * current.add(1);
     * }
     * 
     * // Fill only the interior positions from the previous row.
     * for (int col = 1; col < row; col++) {
     * int value = triangle.get(row - 1).get(col - 1) + triangle.get(row -
     * 1).get(col);
     * current.set(col, value);
     * }
     * 
     * triangle.add(current);
     * }
     * 
     * return triangle;
     * }
     */

    public List<List<Integer>> sol(int n) {
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                row.add(1);
            }

            for (int j = 1; j < i; j++) { // runs only when there are internal columns and only runs forr the internal
                                          // columns
                int x = result.get(i - 1).get(j - 1) + result.get(i - 1).get(j + 1);
                row.set(j, x);
            }
            result.add(row);
        }

        return result;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Number of rows");
        int numRows = sc.nextInt();

        pascals1 obj = new pascals1();

        System.out.println(obj.sol(numRows));
        sc.close();
    }
}

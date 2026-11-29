package ArraysLessons;

import java.util.*;

// Pattern: 2D Matrix Coordinate Swap | Time: O(R * C) | Space: O(R * C)
public class TransposeMatrix {

    public int[][] transpose(int[][] matrix) {
        int row = matrix.length;
        int col = matrix[0].length;
        int[][] result = new int[col][row];
        for(int i=0; i < row; i++){
            for(int j=0; j < col; j++){
                result[j][i] = matrix[i][j];
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TransposeMatrix sol = new TransposeMatrix();

        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        System.out.println("Output 1: " + Arrays.deepToString(sol.transpose(m1))); // Expected: [[1, 4, 7], [2, 5, 8], [3, 6, 9]]

        int[][] m2 = {{1, 2, 3}, {4, 5, 6}};
        System.out.println("Output 2: " + Arrays.deepToString(sol.transpose(m2))); // Expected: [[1, 4], [2, 5], [3, 6]]
    }
}
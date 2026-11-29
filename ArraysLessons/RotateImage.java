package ArraysLessons;

import java.util.*;

// Pattern: In-Place Matrix Transpose + Row Reverse | Time: O(N^2) | Space: O(1)
public class RotateImage {

    public void rotate(int[][] matrix) {
        int n = matrix.length;
        for(int i=0; i < n; i++){
            for(int j=i+1; j < n; j++){
                matrix[i][j] = matrix[i][j] + matrix[j][i];
                matrix[j][i] = matrix[i][j] - matrix[j][i];
                matrix[i][j] = matrix[i][j] - matrix[j][i];
            }
        }

        for(int i=0; i < n; i++){
            int left = 0;
            int right = n-1;
            while(left<right){
                matrix[i][left] = matrix[i][left] + matrix[i][right];
                matrix[i][right] = matrix[i][left] - matrix[i][right];
                matrix[i][left] = matrix[i][left] - matrix[i][right];
                left ++;
                right --;
            }
        }
        
        // 2. Reverse each row using left/right two pointers
    }

    public static void main(String[] args) {
        RotateImage sol = new RotateImage();

        int[][] m1 = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        sol.rotate(m1);
        System.out.println("Output 1: " + Arrays.deepToString(m1));
        // Expected: [[7, 4, 1], [8, 5, 2], [9, 6, 3]]

        int[][] m2 = {{5, 1, 9, 11}, {2, 4, 8, 10}, {13, 3, 6, 7}, {15, 14, 12, 16}};
        sol.rotate(m2);
        System.out.println("Output 2: " + Arrays.deepToString(m2));
        // Expected: [[15, 13, 2, 5], [14, 3, 4, 1], [12, 6, 8, 9], [16, 7, 10, 11]]
    }
}
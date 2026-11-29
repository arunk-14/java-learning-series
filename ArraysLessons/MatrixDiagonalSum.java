package ArraysLessons;

// Pattern: Square Matrix Diagonal Indexing | Time: O(N) | Space: O(1)
public class MatrixDiagonalSum {

    public int diagonalSum(int[][] mat) {
        int sum = 0;
        int columns = mat.length-1;
        for(int i=0; i < mat.length; i++){
            sum += mat[i][i];
            if(i != columns){
                sum += mat[i][columns];
            }
            columns --;
        }
        return sum;
    }

    public static void main(String[] args) {
        MatrixDiagonalSum sol = new MatrixDiagonalSum();

        int[][] mat1 = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        System.out.println("Output 1: " + sol.diagonalSum(mat1)); // Expected: 25

        int[][] mat2 = {
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1},
            {1, 1, 1, 1}
        };
        System.out.println("Output 2: " + sol.diagonalSum(mat2)); // Expected: 8

        int[][] mat3 = {{5}};
        System.out.println("Output 3: " + sol.diagonalSum(mat3)); // Expected: 5
    }
}

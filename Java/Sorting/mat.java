package Java.Sorting;

public class mat {
    public static void main(String[] args) {
        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };
        printmatrix(matrix);
    }

    public static void printmatrix(int[][] matrix) {
        int top = 0;
        int left = 0;
        int right = matrix[0].length - 1;
        int bottom = matrix.length - 1;

        while (top <= bottom && left <= right) {
            
            for (int c = left; c <= right; c++) {
                System.out.print(matrix[top][c] + " ");
            }
            top++;

            
            for (int r = top; r <= bottom; r++) {
                System.out.print(matrix[r][right] + " ");
            }
            right--;

            if (top <= bottom) {
                for (int c = right; c >= left; c--) {
                    System.out.print(matrix[bottom][c] + " ");
                }
                bottom--;
            }

           
            if (left <= right) {
                for (int r = bottom; r >= top; r--) {
                    System.out.print(matrix[r][left] + " ");
                }
                left++;
            }
        }
    }
}

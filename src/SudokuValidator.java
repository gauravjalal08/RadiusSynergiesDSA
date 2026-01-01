public class SudokuValidator {

    public static void main(String[] args) {

        int[][] grid = {
                {5, 3, 0, 0, 7, 0, 0, 0, 0},
                {6, 0, 0, 1, 9, 5, 0, 0, 0},
                {0, 9, 8, 0, 0, 0, 0, 6, 0},
                {8, 0, 0, 0, 6, 0, 0, 0, 3},
                {4, 0, 0, 8, 0, 3, 0, 0, 1},
                {7, 0, 0, 0, 2, 0, 0, 0, 6},
                {0, 6, 0, 0, 0, 0, 2, 8, 0},
                {0, 0, 0, 4, 1, 9, 0, 0, 5},
                {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };

        int row = 0;
        int col = 2;
        int num = 3;

        String result = checkValid(grid, row, col, num);
        System.out.println(result);
    }

    public static String checkValid(int[][] grid, int row, int col, int num) {


        if (grid[row][col] != 0)
            return "Case 1: Number Already fill";


        for (int i = 0; i < 9; i++) {
            if (grid[row][i] == num || grid[i][col] == num)
                return "Case 3: Number is invalid";
        }


        int sr = (row / 3) * 3;
        int sc = (col / 3) * 3;

        for (int i = sr; i < sr + 3; i++) {
            for (int j = sc; j < sc + 3; j++) {
                if (grid[i][j] == num)
                    return "Case 3: Number is invalid";
            }
        }


        return "Case 2: Number is Valid";
    }
}

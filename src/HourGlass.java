public class HourGlass {

    public static void main(String[] args) {

        int[][] arr = {
                {1, 1, 2, 1},
                {1, 1, 4, 1},
                {5, 1, 2, 1},
                {1, 3, 4, 1}
        };

        hourGlassSum(arr);
    }

    public static void hourGlassSum(int[][] arr) {

        for (int i = 0; i <= arr.length - 3; i++) {
            for (int j = 0; j <= arr[0].length - 3; j++) {

                int sum = arr[i][j] + arr[i][j + 1] + arr[i][j + 2]
                        + arr[i + 1][j + 1]
                        + arr[i + 2][j] + arr[i + 2][j + 1] + arr[i + 2][j + 2];

                System.out.print(sum + " ");
            }
            System.out.println();
        }
    }
}

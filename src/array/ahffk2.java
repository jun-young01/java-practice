package array;

public class ahffk2 {
    static void main() {
        int[][] number = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9}//1
        };
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                sum += number[i][j];
            }
        }
        System.out.println(sum);
    }
}

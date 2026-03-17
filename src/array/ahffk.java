package array;

public class ahffk {
    static void main() {
        int[][] score = {
                {90, 80, 70},
                {85, 90, 88},
                {70, 60, 75}
        };
        double average;
        for (int i = 0; i < 3; i++) {
            int total = 0;
            for (int j = 0; j < 3; j++) {
                total += score[i][j];
            }
            average = total / 3.0;
            System.out.println((i + 1) + "번 학생의 총점:" + total + "평균" + average);
        }
    }
}

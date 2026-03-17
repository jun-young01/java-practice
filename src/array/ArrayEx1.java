package array;

public class ArrayEx1 {

    static void main() {
        int[] students = {90, 80, 70, 60, 50};
        int sum = 0;

        for (int i = 0; i < students.length; i++) {
            sum += students[i];


        }
        System.out.println("점수 총합: " + sum);
        int average = sum / students.length;
        System.out.println("점수 평균: " + average);
    }
}

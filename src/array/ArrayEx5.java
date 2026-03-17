package array;

import java.util.Scanner;

public class ArrayEx5 {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("입력 받을 숫자의 개수를 입력하세요:");
        int count = scanner.nextInt();

        int[] numbers = new int[count];
        int total = 0;
        System.out.println(count +"개의 정수를 입력하세요: ");

        for (int i = 0; i < count; i++) {
            numbers[i] = scanner.nextInt();
        }

        for (int i = 0; i < count; i++) {
            total += numbers[i];
        }
        System.out.println("입력한 정수의 합계: " + total);
        double average = (double) total / count;
        System.out.print("입력한 정수의 평균:" + average);
    }
}

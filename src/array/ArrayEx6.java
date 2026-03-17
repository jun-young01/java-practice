package array;

import java.util.Scanner;

public class ArrayEx6 {

    static void main() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("입력 받을 숫자의 개수를 입력하세요: ");
        int n = scanner.nextInt();

        int[] numbers = new int[n];
        int minNumber, maxNumber;

        System.out.println(n + "개의 정수를 입력하세요: ");
        for (int i = 0; i < n; i++) {
            numbers[i] = scanner.nextInt();

        }
        minNumber = numbers[0];
        maxNumber = numbers[0];
        for (int i = 0; i < n; i++) {
            if (numbers[i] < minNumber) {
                minNumber = numbers[i];
            }
            if (numbers[i] > maxNumber) {
                maxNumber = numbers[i];
                }

            }
        System.out.print("최소값: " + minNumber);
        System.out.print("최대값: " + maxNumber);

        }
    }


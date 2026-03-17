package scanner;

import java.util.Scanner;

public class ScannerExGpt1 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("숫자를 입력하세요: ");
        int num1 = scanner.nextInt();

        int sum = 0;

        for (int i = 1; i <= num1; i++) {

            sum += i;

        }
        System.out.print("1부터 " + num1 + "까지의 합: " + sum);
    }
}

package scanner;

import java.util.Scanner;

public class ScannerEx4 {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("구구단의 단 수를 입력해주세요: ");
        int num1 = scanner.nextInt();
        System.out.print(num1 + "단의 구구단: ");

        for (int num2 = 1; num2 <= 9; num2++) {
            int sum = num1 * num2;
            System.out.println(num1 + " * " + num2 + " = " + sum);
        }
    }
}

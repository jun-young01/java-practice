package scanner;

import java.util.Scanner;

public class ScannerEx2 {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("하나의 정수를 입력하세요: ");
        int num1 = scanner.nextInt();

        if (num1 % 2 == 0) {
            System.out.print("입력한 정수는 짝수 입니다");
        } else {
            System.out.print("입력한 정수는 홀수 입니다");
        }
    }
}

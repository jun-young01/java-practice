package scanner;

import java.util.Scanner;

public class tkadnjfrndlf1 {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("숫자를 입력하세요: ");
        int num1 = scanner.nextInt();

        int sum = 0;

        for (int i = 1; i <= num1; i++) {

            if (i % 2 == 1) ;
            sum += i;



        }
        System.out.println("홀수 합: " + sum);
    }
}

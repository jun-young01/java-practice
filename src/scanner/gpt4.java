package scanner;

import java.util.Scanner;

public class gpt4 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("나이를 입력하세요: ");
        int age = scanner.nextInt();

        int nextage = age + 1;

        System.out.println("내년 나이는 " + nextage + "입니다");
    }
}

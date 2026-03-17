package scanner;

import java.util.Scanner;

public class ScannerEx8 {

    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.print("상품의 가격을 입력하세요 (-1을 입력하면 종료): ");
            int foodPrice = scanner.nextInt();

            if (foodPrice < 0) {
                System.out.print("종료합니다");
                break;
            }

            System.out.print("상품의 수량을 입력하세요: ");
            int foodQuantity = scanner.nextInt();

            int sum = 0;
            sum = sum + (foodPrice * foodQuantity);
            int sum2 = 0;
            sum2 = sum + sum2;
            System.out.println("총 비용: " + sum);



        }




    }
}

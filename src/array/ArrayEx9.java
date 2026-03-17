package array;

import java.util.Scanner;

public class ArrayEx9 {
    static void main() {
        int maxProducts = 10;
        String[] productName = new String[maxProducts];
        int[] productPrice = new int[maxProducts];
        int productCount = 0;

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("1.상품등록 | 2.상품목록 | 3.종료");
            int menu = scanner.nextInt();
            scanner.nextLine();

            if (menu == 1) {

                if (productCount >= maxProducts) {
                    System.out.println("더 이상 상품을 등록 할 수 없습니다.");
                    continue;
                }
                System.out.print("상품 이름을 입력하세요:");
                productName[productCount] = scanner.nextLine();

                System.out.print("상품 가격을 입력하세요:");
                productPrice[productCount] = scanner.nextInt();

                productCount++;
            } else if (menu == 2) {
                if (productCount == 0) {
                    System.out.println("등록된 상품이 없습니다");
                    continue;
                }
            }
        }
    }
}

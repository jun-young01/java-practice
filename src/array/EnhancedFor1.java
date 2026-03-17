package array;

public class EnhancedFor1 {
    static void main() {

        int[] numbers = {1, 2, 3, 4, 5};


        //일반 For문
        for (int i = 0; i < numbers.length; i++) {
            int number = numbers[i];
            System.out.println(number);
        }

        for (int number : numbers) {
            System.out.println(number);
        }
    }
}

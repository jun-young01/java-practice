package gpt;

public class arrayGpt3 {

    public static void main() {
        int[] arr = {8, 3, 15, 6, 2};

        int sum = 0;
        int count = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] > 10) {
                count++;
            }



        }
        System.out.println("10보다 큰 수: " + count);

    }
}

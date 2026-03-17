package gpt;

public class arrayGpt4 {

    static void main() {
        int[] arr = {8, 3, 15, 6, 2,};

        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (max < arr[i]) {
                max = arr[i];


            }
        }
        System.out.println("제일 큰 수: " + max);

    }
}

package gpt;

public class ArrayGpt8 {

    static void main() {
        int[] arr = {7, 2, 15, 4, 9};

        int max = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (max < arr[i]) {
                max = arr[i];
            }

        }
        System.out.println("가장 큰 수: " + max);

    }




}

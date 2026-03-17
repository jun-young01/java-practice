package gpt;

public class arrayGpt5 {

    static void main() {
        int[] arr = {8, 3, 15, 6, 2};

        int mini = arr[0];

        for (int i = 0; i < arr.length; i++) {

            if (mini > arr[i]) {
                mini = arr[i];
            }
        }
        System.out.println("최소값은: " + mini);
    }
}

package gpt;

public class arrayGpt2 {

    public static void main() {
        int[] arr = {8, 3, 15, 6, 2};

        int sum = 0;

        for (int i = 0; i < arr.length; i++) {

            sum += arr[i];



        }
        System.out.println("합: " + sum);

        double average = (double) sum / 5;
        System.out.println("평균: " + average);
    }
}

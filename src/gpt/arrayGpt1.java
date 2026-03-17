package gpt;

public class arrayGpt1 {

    static void main() {
        int[] num = {10, 20, 30, 40, 50};


        int sum = 0;

        for (int i = 0; i < num.length; i++) {

            sum += num[i];


        }
        System.out.println("합: " + sum);
    }
}

package method;

public class MethodGpt4 {

    static void main(String[] args) {
        int[] arr = {10, 20, 30};
        System.out.println(average(arr));

    }

    public static double average(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
        }
        double aver = (double) sum / arr.length;
        return aver;

    }
}

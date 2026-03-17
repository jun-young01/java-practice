package method;

public class MethodGpt6 {

    static void main(String[] args) {
        int[] arr = {8, 3, 15, 6, 2};
        printMinMax(arr);
    }

    public static void printMinMax(int[] arr) {
        int max = arr[0];
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
            if (min > arr[i]) {
                min = arr[i];
            }

        }
        System.out.print("최대:" + max);
        System.out.print("최소:" + min);
    }
}

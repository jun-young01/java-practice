package method;

public class MethodPr7 {

    static void main(String[] args) {
        int[] arr = {3, 9, 12, 15, 7};
        System.out.println(maxValue(arr));
    }

    public static int maxValue(int[] arr) {
        int max = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        return max;
    }
}

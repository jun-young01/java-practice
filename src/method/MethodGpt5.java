package method;

public class MethodGpt5 {

    static void main(String[] args) {
        int[] arr = {3, 6, 9, 12, 15};
        System.out.println(countEven(arr));

    }

    public static int countEven(int[] arr) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            } else {

            }
        }
        return count;
    }
}

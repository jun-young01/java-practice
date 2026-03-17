package method;

public class MethodPr6 {

    public static void main(String[] args) {
        System.out.println(isEven(2));
    }

    public static boolean isEven(int num) {

        if (num % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}

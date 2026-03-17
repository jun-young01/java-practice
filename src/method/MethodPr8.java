package method;

public class MethodPr8 {

    public static void main(String[] args) {

        boolean num1 = isEven(4);
        System.out.println(num1);
    }

    public static boolean isEven(int a) {

        if (a % 2 == 0) {
            return true;
        } else {
            return false;
        }
    }
}

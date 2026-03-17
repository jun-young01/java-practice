package method;

public class MethodGpt7Ref {

    static void main(String[] args) {

        int factorial = factorial(5);
        System.out.println(factorial);
    }

    public static int factorial(int n) {
        int result = 1;

        for (int i = n; i >= 1; i--) {
            result *= i;
        }
        return result;
    }
}

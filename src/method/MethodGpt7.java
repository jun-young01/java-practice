package method;

public class MethodGpt7 {

    static void main(String[] args) {

        int factorial = factorial(5);
        System.out.println(factorial);
    }

    public static int factorial(int n) {
        int result = 1;

        for (int i = 1; i <= n; n--) { // i를 감소 시키게 바꿔야함 i = n으로
            result *= n;
        }
        return result;
    }
}

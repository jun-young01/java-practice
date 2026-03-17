package method;

public class MethodPr1 {

    public static void main(String[] args) {
        int sum1 = add(3, 5);
        System.out.println("두 수의 합: " + sum1);

    }

    public static int add(int a, int b) {
        int sum = a + b;
        return sum;

    }
}

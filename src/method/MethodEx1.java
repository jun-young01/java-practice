package method;

public class MethodEx1 {

    static void main(String[] args) {
        String message = "Hello World";
        message(message, 3);
        message(message, 5);
        message(message, 7);
    }

    public static void message(String message, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(message);
        }
    }
}

package method;

public class MethodGpt1 {

    static void main(String[] args) {
        String result = checkNumber(4);
        System.out.println(result);
    }

    public static String checkNumber(int num) {

        if (num > 0) {
            return "양수";
        } else if (num == 0) {
            return "0";
        } else {
            return "음수";
        }
    }
}

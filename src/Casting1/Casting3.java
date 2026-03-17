package Casting1;

public class Casting3 {

    static void main(String[] args) {
        int div1 = 3 / 2;
        System.out.println("div1 = " + div1);

        double div2 = 3 / 2;
        System.out.println("div2 = " + div2); // 3 / 2 = 1 int + int 여서 1 이 나오고 int > double 로
                                                  //자동형변환이 발생 하여 1 > 1.0
        double div3 = 3.0 / 2;
        System.out.println("div3 = " + div3);

        double div4 = (double) 3 / 2;
        System.out.println("div4 = " + div4);

    }
}

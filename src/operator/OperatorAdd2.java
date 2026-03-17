package operator;

public class OperatorAdd2 {

   public static void main(String[] args) {
       int a = 1;
       int b = 2;

       b = ++a; //a 값을 먼저 증가시키고 그결과를 b에 대입
       System.out.println("a = " + a + ", b = " + b);


       a = 1;//a 값을 다시 1로 지정
       b = 0;//b 값을 다시 0으로 지정

       b = a++; //a의 현재 값을 b에 먼저 대입하고, 그 후 a값을 증가시킴ㅁㄴㅁㄴ ㅠㅠ
       System.out.println("a = " + a + ", b = " + b);

    }
}

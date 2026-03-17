package cond;

public class ScoreEx2 {

    static void main(String[] args) {
        int distancce = 500 ;

        if (distancce <= 1) {
            System.out.println("도보");
        } else if (distancce <= 10) {
            System.out.println("자전거");
        } else if (distancce <= 100) {
            System.out.println("자동차");
        } else  {
            System.out.println("비행기");
        }
    }
}

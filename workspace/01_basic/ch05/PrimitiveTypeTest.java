package ch05;

public class PrimitiveTypeTest {

    public static void main(String[] args) {

        int age; // 변수 선언
        age = 25;
        System.out.println(age);

        age = 30;
        System.out.println(age);

        int score = 100;
        System.out.println(score);

        short s = 10000;
        System.out.println(s);

        int num = 10000000;
        System.out.println(num);

        long bigNum = 100000000L;
        System.out.println(bigNum);

        double pi = 3.1415926535;
        System.out.println(pi);
        System.out.println(pi*5*5);
        System.out.println(pi*4*4);

        float shortPi = 3.14F;
        System.out.println(shortPi);

        boolean isGoode = true;
        System.out.println(isGoode);

        boolean isMan = false;
        System.out.println(isMan);

        String firstname = "멋쟁이";
        String lastname = "사자처럼";

        System.out.println(firstname);
        System.out.println(lastname);
        System.out.println(firstname+""+lastname);

        final double PI = 3.1415926535;
        System.out.println(PI);
    }
}
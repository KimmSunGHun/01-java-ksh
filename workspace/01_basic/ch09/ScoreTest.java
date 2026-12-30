package ch09;

public class ScoreTest {
    public static void main(String[] args) {
        int harukor = 100;
        int harueng = 90;
        int haruMath = 85;

        int namukor = 90;
        int namueng = 80;
        int namuMath = 75;

        // 각 학생의 총점과 평균 출력
        int haruSum = harukor + harueng + haruMath;
        double haruAvg = haruSum / 3.0;
        //haruAvg = Math.round(haruAvg);            //소수점첫째자리 반올림
        haruAvg = Math.round(haruAvg * 10) / 10.0;  //소수점둘째자리 반올림
        System.out.println("하루의 총점: "+ haruSum);
        System.out.println("하루의 평균: "+ haruAvg);

        int namuSum = namukor + namueng + namuMath;
        double namuAvg = namuSum / 3.0;
        System.out.println("나무의 총점: "+ namuSum);
        System.out.println("나무의 평균: "+ namuAvg);
        // 반 총점과 평균 출력
        int totalSum = haruSum + namuSum;
        double totalAvg = totalSum/ (3*2.0);
        System.out.println("전체 총점: "+ totalSum);
        System.out.println("전체 평균: "+ totalAvg);
    }
}

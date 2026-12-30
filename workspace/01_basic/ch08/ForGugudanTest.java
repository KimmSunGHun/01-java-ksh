package ch08;

public class ForGugudanTest {
    public static void main(String[] args) {
        // 명령행 매개변수 추출
        int dan = Integer.parseInt(args[0]);

        for(int i=1; i<=9; i++){
            System.out.printf("%d x %d = %d",i ,dan, dan*i);
        }
    }
}

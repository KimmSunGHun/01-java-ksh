package ch08;

public class ForCountDownTest {
    public static void main(String[] args) throws InterruptedException {
        for(int i=10; i>0; i--){
            System.out.println("카운트 다운: "+i);
            Thread.sleep(1000);
        }
        System.out.println("2027년이 밝았습니다! 새해복 많이 받으세요!");
    }
}

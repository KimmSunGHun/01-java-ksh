package ch08;

public class ForGugudanAllTest {
    public static void main(String[] args) {
        gugudan1();
    }

    static void gugudan1(){
        for(int i=1; i<=9; i++){
            for(int k=2; k<=9; k++){
                System.out.printf("%d * %d = %d\t",k,i,i*k);
            }
            System.out.println();
        }
    }
}

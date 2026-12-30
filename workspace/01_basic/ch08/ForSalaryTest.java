package ch08;

public class ForSalaryTest {
    public static void main(String[] args) {
        long salary = 1;

        for(long month = 1;month<=36; month++){
            salary *= 2;
            System.out.println(month + "개월차 급여: " + salary);
        }

        System.out.println("3년쨰의 급여:"+salary);
    }
}

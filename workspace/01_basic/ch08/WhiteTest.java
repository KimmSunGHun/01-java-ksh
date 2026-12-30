package ch08;

// 1부터 5까지의 합계를 구하시오.
public class WhiteTest {
    public static void main(String[] args) {
        int i = 1;
        int num = 5;
        int sum = 0;

        //반복문 없이 구현
        /*
//        sum = sum + i;
//        System.out.println("i "+ i + "Sum:"+num + "까지의 합계: "+sum);
//        i++;
//
//        sum = sum + i;
//        System.out.println("i "+ i + "Sum:"+num + "까지의 합계: "+sum);
//        i++;
//
//        sum = sum + i;
//        System.out.println("i "+ i + "Sum:"+num + "까지의 합계: "+sum);
//        i++;
//
//        sum = sum + i;
//        System.out.println("i "+ i + "Sum:"+num + "까지의 합계: "+sum);
//        i++;
//
//        sum = sum + i;
//        System.out.println("i "+ i + "Sum:"+num + "까지의 합계: "+sum);
//        i++;
        */

        // while로 구현
        while (i <= num){
            sum = sum + i;
            System.out.println("i "+ i + ", Sum:"+sum);
            i++;
        }
        i = 1;
        System.out.println(i + "부터" + num + "까지의 합계: "+sum);
    }
}

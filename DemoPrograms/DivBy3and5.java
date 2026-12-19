package DemoPrograms;

import java.util.Scanner;

public class DivBy3and5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        if(num % 3 == 0 && num % 5 ==0 ){
            System.out.printf("%d is divisible by 3 and 5.", num);
        }
        else{
            System.out.printf("%d is divisible by 3 and 5.", num);
        }
    }
}

package DemoPrograms;

import java.util.Scanner;

public class identifyPrimeInRange {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int minRange = sc.nextInt();
        int maxRange = sc.nextInt();

        for(int i = minRange; i <= maxRange; i++){
            if(isPrime(i)){
                System.out.println(i);
            }
        }
    }

    public static boolean isPrime(int n){
        if(n == 1){
            return false;
        }

        for(int i = 2; i <= Math.sqrt(n); i++){
            if(n % i == 0){
                return false;
            }
        }

        return true;
    }
}

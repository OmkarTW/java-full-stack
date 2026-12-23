package DemoPrograms;

import java.util.Scanner;

public class countEvenOddInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int evenCount = 0, oddCount = 0;
        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
            if(arr[i] % 2 == 0) evenCount++;
            else oddCount++;
        }

        System.out.println("Even Elements: " + evenCount);
        System.out.println("Odd Elements: " + oddCount);

    }
}

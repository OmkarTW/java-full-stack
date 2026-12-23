package DemoPrograms;

import java.util.Scanner;

public class smallestElementInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int size = sc.nextInt();
        int max = Integer.MIN_VALUE, min = Integer.MAX_VALUE;
        int[] arr = new int[size];

        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
            if(arr[i] > max) max = arr[i];
            if (arr[i] < min) min = arr[i];
        }

        System.out.println("Largest Elements: " + max);
        System.out.println("Smallest Elements: " + min);

    }
}


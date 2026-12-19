package DemoPrograms;

import java.util.HashSet;
import java.util.Locale;
import java.util.Scanner;

public class Pangram {
    public static boolean isPangram(String inputStr){
        HashSet<Character> set = new HashSet<>();

        for(char ch = 'a'; ch <= 'z'; ch++) {
            set.add(ch);
        }

        for(int i = 0; i < inputStr.length(); i++) {
            if (set.contains(inputStr.charAt(i))) {
                set.remove(inputStr.charAt(i));
            }
            else{
                continue;
            }
        }

        if(set.isEmpty()){
            return true;
        }
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputStr = sc.nextLine();
        System.out.println(isPangram(inputStr.toLowerCase()));

    }
}

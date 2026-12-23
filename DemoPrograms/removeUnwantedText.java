
package DemoPrograms;

import java.util.HashSet;
import java.util.Scanner;
import java.util.StringTokenizer;

public class removeUnwantedText {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputStr = sc.nextLine();

        StringTokenizer str = new StringTokenizer(inputStr, " ");

        while(str.hasMoreTokens()) {
            String word = str.nextToken();

            if(!isUnwanted(word)) {
                System.out.println(word);
            }
        }
    }

    public static boolean isUnwanted(String str) {

        HashSet<Character> specialChars = new HashSet<>();

        specialChars.add('@');
        specialChars.add('#');
        specialChars.add('$');
        specialChars.add('%');
        specialChars.add('&');
        specialChars.add('*');
        specialChars.add('\'');
        specialChars.add('\\');
        specialChars.add('₹');

        if(str.startsWith("www.")) return true;
        if(str.endsWith(".com")) return true;

        for(char ch : str.toCharArray()) {
            if(specialChars.contains(ch)) {
                return true;
            }
        }

        return false;
    }
}

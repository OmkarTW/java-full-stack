package DemoPrograms;

import java.util.HashMap;
import java.util.Scanner;
import java.util.StringTokenizer;

public class emailIdentifier {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String inputStr = sc.nextLine();

        StringTokenizer str = new StringTokenizer(inputStr, " ");

        HashMap<String, Integer> mpp = new HashMap<>();

        while(str.hasMoreTokens()) {
            String word = str.nextToken();

            if(isEmail(word)) {
                mpp.put(word, mpp.getOrDefault(word, 0) + 1);
            }

        }

        for (HashMap.Entry<String, Integer> entry : mpp.entrySet()) {
            System.out.println(entry.getKey() + ": " + entry.getValue());
        }

        System.out.println("Total unique emails are: " + mpp.size());
    }

    public static boolean isEmail(String str) {

        if(str.contains("@") && str.endsWith(".com")){
            return true;
        }
        return false;
    }
}





package DemoPrograms;

import java.util.*;

public class SpamIdentifier {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine());

        String[] messages = new String[size];

        int count = 0;

        for(int i = 0; i < size; i++) {
            messages[i] = sc.nextLine();
        }

        for(String message : messages) {

            if(isSpam(message)) {
                System.out.println("--- SPAM MESSAGE IDENTIFIED ---");
                count++;
            }
            else {
                System.out.println(message);
            }
        }

        System.out.println("Total SPAMS identified: " + count);

        sc.close();
    }

    public static boolean isSpam(String message) {

        String lowerCaseText = message.toLowerCase();

        final Set<String> SPAM_KEYWORDS = Set.of(
                "money", "cash", "$$$",
                "urgent", "act",
                "guaranteed", "miracle",
                "free", "gift", "winner",
                "congratulations", "selected",
                "click", "verify", "expired", "password"
        );

        return SPAM_KEYWORDS.stream()
                .anyMatch(lowerCaseText::contains);
    }
}

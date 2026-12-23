
package DemoPrograms;

import java.util.*;

public class FeedbackAnalyzer {

    private static final Set<String> positive = new HashSet<>(Arrays.asList(
            "good", "great", "excellent", "amazing",
            "happy", "satisfied", "helpful", "friendly",
            "wonderful", "recommend"
    ));

    private static final Set<String> negative = new HashSet<>(Arrays.asList(
            "bad", "poor", "terrible", "worst",
            "disappointed", "rude", "useless", "horrible",
            "slow", "expensive"
    ));

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int size = Integer.parseInt(sc.nextLine());

        for(int i = 0; i < size; i++) {

            String feedback = sc.nextLine().toLowerCase();

            boolean isPositive = false;
            boolean isNegative = false;

            String[] words = feedback.split("\\W+");

            for(String word : words) {

                if(positive.contains(word))
                    isPositive = true;

                if(negative.contains(word))
                    isNegative = true;
            }

            if(isPositive && !isNegative)
                System.out.println("POSITIVE FEEDBACK");

            else if(isNegative && !isPositive)
                System.out.println("NEGATIVE FEEDBACK");

            else if(isPositive && isNegative)
                System.out.println("MIXED FEEDBACK");

            else
                System.out.println("NEUTRAL FEEDBACK");
        }

        sc.close();
    }
}

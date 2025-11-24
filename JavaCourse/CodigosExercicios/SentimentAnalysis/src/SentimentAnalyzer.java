import java.util.Arrays;

public class SentimentAnalyzer {
    // Tip: labeled continue can be used when iterating featureSet + convert review to lower-case
    public static int[] detectProsAndCons(String review, String[][] featureSet, String[] posOpinionWords,
                                          String[] negOpinionWords) {
        int[] featureOpinions = new int[featureSet.length]; // output
        review = review.toLowerCase();

        loop:
        for (int i = 0; i < featureSet.length; i++) {
            for (int j = 0; j < featureSet[i].length; j++) {
                featureOpinions[i] = getOpinionOnFeature(review, featureSet[i][j], posOpinionWords, negOpinionWords);
                if (featureOpinions[i] == -1 || featureOpinions[i] == 1) {
                    continue loop;
                }
            }
        }

        return featureOpinions;
    }

    // First invoke checkForWasPhrasePattern and
    // if it cannot find an opinion only then invoke checkForOpinionFirstPattern
    private static int getOpinionOnFeature(String review, String feature, String[] posOpinionWords, String[] negOpinionWords) {
        int opinion = 0;
        opinion = checkForWasPhrasePattern(review, feature, posOpinionWords, negOpinionWords);
        if (opinion == 0) {
            opinion = checkForOpinionFirstPattern(review, feature, posOpinionWords, negOpinionWords);
        }
        return opinion;
    }

    // Tip: Look at String API doc. Methods like indexOf, length, substring(beginIndex), startsWith can come into play
    // Return 1 if positive opinion found, -1 for negative opinion, 0 for no opinion
    // You can first look for positive opinion. If not found, only then you can look for negative opinion
    private static int checkForWasPhrasePattern(String review, String feature, String[] posOpinionWords, String[] negOpinionWords) {
        int opinion = 0;
        String pattern = feature + " was ";
        String nextWord = "";
        int startIndex = review.indexOf(pattern);
        if(startIndex != -1) {
            String afterPattern = review.substring(startIndex + pattern.length());
            String words[] = afterPattern.split(" ");
            if(words.length > 0) {
                nextWord = words[0];
            }
            System.out.println(nextWord);
            System.out.println(pattern);
            System.out.println(afterPattern);

            opinion = checkForPositiveOrNegativeWord(nextWord, posOpinionWords, negOpinionWords);

        }

        return opinion;
    }

    // You can first look for positive opinion. If not found, only then you can look for negative opinion
    private static int checkForOpinionFirstPattern(String review, String feature, String[] posOpinionWords,
                                                   String[] negOpinionWords) {
        // Extract sentences as feature might appear multiple times.
        // split() takes a regular expression and "." is a special character
        // for regular expression. So, escape it to make it work!!
        String[] sentences = review.split("\\.");
        int opinion = 0;

        // your code for processing each sentence. You can return if opinion is found in a sentence (no need to process subsequent ones)
        for (String sentence : sentences) {
            if (sentence.contains(feature)) {
                String[] words = sentence.split(" ");
                for (int i = 0; i < words.length; i++) {
                    String current = words[i].replaceAll("[^a-z]", "");
                    if (current.equals(feature)) {
                        String previous = words[i - 1].replaceAll("[^a-z]", "");
                        opinion = checkForPositiveOrNegativeWord(previous, posOpinionWords, negOpinionWords);
                        if (opinion!=0) return opinion;
                    }
                }
            }
        }

        return opinion;
    }

    private static int checkForPositiveOrNegativeWord(String word, String [] posOpinionWords, String[] negOpinionWords) {
        word = word.replaceAll("[^a-z]", "");
        for (int i = 0; i < posOpinionWords.length; i++) {
            if (word.equals(posOpinionWords[i])) {
                return 1;
            }
        }
        for (int i = 0; i < negOpinionWords.length; i++) {
            if (word.equals(negOpinionWords[i])) {
                return -1;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        String review = "Haven't been here in years! Fantastic service and the food was delicious! Definetly will be a frequent flyer! Francisco was very attentive";

        //String review = "Sorry OG, but you just lost some loyal customers. Horrible service, no smile or greeting just attitude. The breadsticks were stale and burnt, appetizer was cold and the food came out before the salad.";

        String[][] featureSet = {
                { "ambiance", "ambience", "atmosphere", "decor" },
                { "dessert", "ice cream", "desert" },
                { "food" },
                { "soup" },
                { "service", "management", "waiter", "waitress", "bartender", "staff", "server" } };
        String[] posOpinionWords = { "good", "fantastic", "friendly", "great", "excellent", "amazing", "awesome",
                "delicious" };
        String[] negOpinionWords = { "slow", "bad", "horrible", "awful", "unprofessional", "poor" };

        int[] featureOpinions = detectProsAndCons(review, featureSet, posOpinionWords, negOpinionWords);
        System.out.println("Opinions on Features: " + Arrays.toString(featureOpinions));
    }
}
import java.util.Arrays;
import java.util.function.Predicate;
import java.util.function.ToLongFunction;

public class WordFilter {
    private static final String VOWELS = "aeiouyAEIOUY";

    private final Predicate<String> isLatin = word -> word.chars()
            .allMatch(c -> (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z'));

    private final ToLongFunction<String> countVowels = word -> word.chars()
            .filter(c -> VOWELS.indexOf(c) >= 0)
            .count();

    private final Predicate<String> isBalanced = word -> countVowels.applyAsLong(word) * 2 == word.length();

    public String[] findLatinWords(String text) {
        return Arrays.stream(text.trim().split("\\s+"))
                .filter(word -> !word.isEmpty())
                .filter(isLatin)
                .toArray(String[]::new);
    }

    public String[] findBalancedWords(String[] words) {
        return Arrays.stream(words)
                .filter(isBalanced)
                .toArray(String[]::new);
    }
}

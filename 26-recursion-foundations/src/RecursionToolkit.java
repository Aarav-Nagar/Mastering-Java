/**
 * Small, side-effect-free examples of recursive problem solving.
 */
public final class RecursionToolkit {
    private RecursionToolkit() {
        // Utility class.
    }

    public static long factorial(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Factorial is undefined for negative numbers.");
        }
        if (number <= 1) {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static int greatestCommonDivisor(int first, int second) {
        first = Math.abs(first);
        second = Math.abs(second);
        if (second == 0) {
            return first;
        }
        return greatestCommonDivisor(second, first % second);
    }

    public static int sumTo(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("sumTo requires a non-negative number.");
        }
        if (number == 0) {
            return 0;
        }
        return number + sumTo(number - 1);
    }

    public static String reverse(String text) {
        requireText(text);
        if (text.length() <= 1) {
            return text;
        }
        return reverse(text.substring(1)) + text.charAt(0);
    }

    public static boolean isPalindrome(String text) {
        requireText(text);
        String normalized = text.replaceAll("[^A-Za-z0-9]", "").toLowerCase();
        return isPalindrome(normalized, 0, normalized.length() - 1);
    }

    private static boolean isPalindrome(String text, int left, int right) {
        if (left >= right) {
            return true;
        }
        if (text.charAt(left) != text.charAt(right)) {
            return false;
        }
        return isPalindrome(text, left + 1, right - 1);
    }

    public static int countVowels(String text) {
        requireText(text);
        return countVowels(text, 0);
    }

    private static int countVowels(String text, int index) {
        if (index == text.length()) {
            return 0;
        }
        char letter = Character.toLowerCase(text.charAt(index));
        int vowelHere = "aeiou".indexOf(letter) >= 0 ? 1 : 0;
        return vowelHere + countVowels(text, index + 1);
    }

    private static void requireText(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Text cannot be null.");
        }
    }
}

/**
 * Runs a compact tour of the recursive methods in {@link RecursionToolkit}.
 */
public class RecursionDemo {
    public static void main(String[] args) {
        System.out.println("Recursion Foundations");
        System.out.println("----------------------");
        System.out.println("8! = " + RecursionToolkit.factorial(8));
        System.out.println("gcd(84, 30) = " + RecursionToolkit.greatestCommonDivisor(84, 30));
        System.out.println("sum 1 through 10 = " + RecursionToolkit.sumTo(10));

        String phrase = "Never odd or even";
        System.out.println("reverse of 'call stack' = " + RecursionToolkit.reverse("call stack"));
        System.out.println("'" + phrase + "' is a palindrome: "
                + RecursionToolkit.isPalindrome(phrase));
        System.out.println("vowels in 'recursive thinking' = "
                + RecursionToolkit.countVowels("recursive thinking"));
    }
}

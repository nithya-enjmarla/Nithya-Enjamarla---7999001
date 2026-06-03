import java.util.*;

public class Exercises11To20 {

    // Exercise 12 - Method Overloading
    static int add(int a, int b) {
        return a + b;
    }

    static double add(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        // 11. Factorial
        System.out.println("===== Exercise 11: Factorial =====");
        int n = 5;
        long fact = 1;
        for(int i = 1; i <= n; i++)
            fact *= i;
        System.out.println("Factorial of " + n + " = " + fact);

        // 12. Method Overloading
        System.out.println("\n===== Exercise 12: Method Overloading =====");
        System.out.println("add(10,20) = " + add(10,20));
        System.out.println("add(10.5,20.5) = " + add(10.5,20.5));

        // 13. Fibonacci Series
        System.out.println("\n===== Exercise 13: Fibonacci =====");
        int a = 0, b = 1;
        for(int i=1;i<=10;i++){
            System.out.print(a + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
        System.out.println();

        // 14. Array Sum
        System.out.println("\n===== Exercise 14: Array Sum =====");
        int arr[] = {10,20,30,40,50};
        int sum = 0;
        for(int x : arr)
            sum += x;
        System.out.println("Sum = " + sum);

        // 15. Array Average
        System.out.println("\n===== Exercise 15: Array Average =====");
        System.out.println("Average = " + (double)sum/arr.length);

        // 16. Largest Element
        System.out.println("\n===== Exercise 16: Largest Element =====");
        int max = arr[0];
        for(int x : arr)
            if(x > max)
                max = x;
        System.out.println("Largest = " + max);

        // 17. String Length
        System.out.println("\n===== Exercise 17: String Length =====");
        String str = "Java Programming";
        System.out.println("Length = " + str.length());

        // 18. String Reverse
        System.out.println("\n===== Exercise 18: Reverse String =====");
        String rev = new StringBuilder(str).reverse().toString();
        System.out.println(rev);

        // 19. Palindrome Check
        System.out.println("\n===== Exercise 19: Palindrome =====");
        String word = "madam";
        String reverse =
                new StringBuilder(word).reverse().toString();

        if(word.equals(reverse))
            System.out.println(word + " is Palindrome");
        else
            System.out.println(word + " is Not Palindrome");

        // 20. Count Vowels
        System.out.println("\n===== Exercise 20: Count Vowels =====");
        String text = "Java Programming";
        int vowels = 0;

        for(char c : text.toLowerCase().toCharArray()){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')
                vowels++;
        }

        System.out.println("Vowels = " + vowels);
    }
}
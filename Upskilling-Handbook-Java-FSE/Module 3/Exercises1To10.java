import java.util.*;

public class Exercises1To10 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // 1. Hello World
        System.out.println("===== Exercise 1: Hello World =====");
        System.out.println("Hello, World!");

        // 2. Simple Calculator
        System.out.println("\n===== Exercise 2: Calculator =====");
        int a = 10, b = 5;
        System.out.println("Addition = " + (a + b));
        System.out.println("Subtraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));
        System.out.println("Division = " + (a / b));

        // 3. Even or Odd
        System.out.println("\n===== Exercise 3: Even or Odd =====");
        int num = 7;
        if (num % 2 == 0)
            System.out.println(num + " is Even");
        else
            System.out.println(num + " is Odd");

        // 4. Leap Year
        System.out.println("\n===== Exercise 4: Leap Year =====");
        int year = 2024;
        if ((year % 4 == 0 && year % 100 != 0) || year % 400 == 0)
            System.out.println(year + " is a Leap Year");
        else
            System.out.println(year + " is Not a Leap Year");

        // 5. Multiplication Table
        System.out.println("\n===== Exercise 5: Multiplication Table =====");
        int n = 5;
        for (int i = 1; i <= 10; i++)
            System.out.println(n + " x " + i + " = " + (n * i));

        // 6. Data Types
        System.out.println("\n===== Exercise 6: Data Types =====");
        int i = 10;
        float f = 5.5f;
        double d = 25.75;
        char c = 'A';
        boolean flag = true;

        System.out.println("int = " + i);
        System.out.println("float = " + f);
        System.out.println("double = " + d);
        System.out.println("char = " + c);
        System.out.println("boolean = " + flag);

        // 7. Type Casting
        System.out.println("\n===== Exercise 7: Type Casting =====");
        double x = 12.75;
        int y = (int) x;
        System.out.println("Double Value = " + x);
        System.out.println("Converted Int = " + y);

        int z = 20;
        double z1 = z;
        System.out.println("Int Value = " + z);
        System.out.println("Converted Double = " + z1);

        // 8. Operator Precedence
        System.out.println("\n===== Exercise 8: Operator Precedence =====");
        int result1 = 10 + 5 * 2;
        int result2 = (10 + 5) * 2;
        System.out.println("10 + 5 * 2 = " + result1);
        System.out.println("(10 + 5) * 2 = " + result2);

        // 9. Grade Calculator
        System.out.println("\n===== Exercise 9: Grade Calculator =====");
        int marks = 85;

        if (marks >= 90)
            System.out.println("Grade A");
        else if (marks >= 80)
            System.out.println("Grade B");
        else if (marks >= 70)
            System.out.println("Grade C");
        else if (marks >= 60)
            System.out.println("Grade D");
        else
            System.out.println("Grade F");

        // 10. Number Guessing Game (Demo)
        System.out.println("\n===== Exercise 10: Number Guessing Game =====");
        int target = 50;
        int guess = 50;

        if (guess == target)
            System.out.println("Correct! Number guessed successfully.");
        else
            System.out.println("Try Again!");

        sc.close();
    }
}
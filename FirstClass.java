import java.util.*;

class FirstClass {
    public static void main(String args[]) {
        System.out.println("Hello World!"); // Will Print in new line
        System.out.print("My Name is Yashaswini Annam. "); // Will print in same line
        System.out.println("I am pursuing B.Tech in CSE(AIML)");
        System.out.print("I am learning Java from Scratch\nIt is important for Placements. "); // Use of '\n'
        // We can type 'sout' and press Tab to display System.out.println automatically.
        System.out.println("Automatic through 'sout' :) ");

        // Defining Variables and Datatypes
        String name = "Yashaswini Annam";
        int age = 19;
        double height = 5.3;
        System.out.println(name);
        System.out.println(age);
        System.out.println(height);

        // Taking Input from the User
        System.out.println("What is your favorite movie?");
        Scanner sc = new Scanner(System.in);
        String favorite_movie = sc.nextLine(); // Takes entire line as input
        System.out.println(favorite_movie);

        System.out.println("What is your favorite food?");
        // Scanner sc = new Scanner(System.in); // There is no need to write this again
        // (Error)
        String favorite_movie2 = sc.next(); // Takes only first word/token as input
        System.out.println(favorite_movie2);

        System.out.println("Enter first number: ");
        sc.nextLine();
        int a = sc.nextInt(); // Takes Integer as Input
        System.out.println("Enter second number: ");
        int b = sc.nextInt();
        System.out.println(a + b);

        // If - Else - Else if Statement
        System.out.println("Enter a number");
        int number = sc.nextInt();
        if (number > 0) {
            System.out.println("The number is positive");
        } else if (number < 0) {
            System.out.println("The number is negative");
        } else {
            System.out.println("The number is zero");
        }

        // Switch Case
        System.out.println("Enter any two numbers");
        int num1 = sc.nextInt();
        int num2 = sc.nextInt();
        System.out.println(
                "Select your operation:\n1. Addition\t2. Subtraction\t3. Multiplication\t4. Dividion\t5. Remainder"); // backslash
                                                                                                                      // T
                                                                                                                      // is
                                                                                                                      // used
                                                                                                                      // for
                                                                                                                      // tab
        int selection = sc.nextInt();
        switch (selection) {
            case 1:
                System.out.println(num1 + num2);
                break;
            case 2:
                System.out.println(num1 - num2);
                break;
            case 3:
                System.out.println(num1 * num2);
                break;
            case 4:
                System.out.println(num1 / num2);
                break;
            case 5:
                System.out.println(num1 % num2);
                break;
            default:
                System.out.println("You have selected Invalid Option");
        }

        // Loops
        // Print all the even numbers till the number n
        System.out.println();
        System.out.println("Print all the even numbers till the number n");
        System.out.println("Enter a number");
        int num3 = sc.nextInt();
        for (int i = 0; i <= num3; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
            }
        }

    }
}
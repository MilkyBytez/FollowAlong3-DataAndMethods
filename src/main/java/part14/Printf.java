package part14;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=9954s
//        starts at about 2:45:54 — stop at about 2:56:50, when he says
//        "if you would like a copy of all this code"
// Guide: GUIDE.md in this folder, Video 2 — the same lesson, written out step by step
//
// Part 14, video 2 — the printf method
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called Printf.
//    Leave the "package part14;" line and the "public class Printf" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the Printf class
public class Printf {
    // main method where the program starts running
    public static void main(String[] args) {
        // creates a boolean variable that stores true or false
        boolean myBoolean = true;
        // creates a character variable that stores the @ symbol
        char myChar = '@';
        // creates a String variable that stores the word Bro
        String myString = "Bro";
        // creates an integer variable that stores the number 50
        int myInt = 50;
        // creates a double variable that stores the number 1000
        double myDouble = 1000;

        // prints the boolean value using %b
        System.out.printf("%b\n", myBoolean);
        // prints the character using %c
        System.out.printf("%c\n", myChar);
        // prints the String using %s
        System.out.printf("%s\n", myString);
        // prints the integer using %d
        System.out.printf("%d\n", myInt);
        // prints the double using %f
        System.out.printf("%f\n", myDouble);

        // Hello with the name right-aligned in a space of 10 characters
        System.out.printf("Hello %10s\n", myString);
        // Hello with the name left-aligned in a space of 10 characters
        System.out.printf("Hello %-10s!\n", myString);

        // prints the money amount with the default decimal places
        System.out.printf("You have this much money %f\n", myDouble);
        // rints the money amount with 2 decimal places
        System.out.printf("You have this much money %.2f\n", myDouble);
        // prints the money amount with 1 decimal place
        System.out.printf("You have this much money %.1f\n", myDouble);

        // prints the number left in a space of 20 characters
        System.out.printf("You have this much money %-20f!\n", myDouble);
        // prints the number right in a space of 20 characters
        System.out.printf("You have this much money %20f!\n", myDouble);
        // prints the number with a plus sign in front of it
        System.out.printf("You have this much money %+f\n", myDouble);
        // prints the number with a plus sign in front of it again
        System.out.printf("You have this much money %+f\n", -myDouble);
        // This adds zeros to the beginning to fill the 20 character space.
        System.out.printf("You have this much money %020f\n", myDouble);
        // This adds commas to the number to make it easier to read.
        System.out.printf("You have this much money %,f\n", myDouble);
    }
}
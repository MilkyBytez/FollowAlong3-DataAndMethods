package part11;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=7467s
//        starts at about 2:04:27 — stop at about 2:11:35, when he says "that's the basics of wrapper classes"
// Guide: GUIDE.md in this folder, steps 11–15
//
// Part 11 — wrapper classes
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called WrapperClasses.
//    Leave the "package part11;" line and the "public class WrapperClasses" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the public WrapperClasses class
public class WrapperClasses {
    // main method where the program starts running
    public static void main(String[] args) {
        // creates a Boolean variable that stores true or false
        Boolean a = true;
        // creates a Character variable that stores the @ symbol
        Character b = '@';
        // creates an Integer variable that stores the number 123
        Integer c = 123;
        // creates a Double variable that stores a decimal number 3.14
        Double d = 3.14;
        // creates a String variable that stores the word Bro
        String e = "Bro";

        // checks if a is equal to true
        if (a == true) {
            // prints a message if the condition is true
            System.out.println("This is true");
        }
        // checks if b is equal to the @ symbol
        if (b == '@') {
            // prints a message if the condition is true
            System.out.println("This is true");
        }
    }
}

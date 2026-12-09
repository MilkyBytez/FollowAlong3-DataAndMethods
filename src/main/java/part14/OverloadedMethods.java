package part14;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=9618s
//        starts at about 2:40:18 — stop at about 2:45:29, when he says
//        "if you would like a copy of all this code"
// Guide: GUIDE.md in this folder, Video 1 — the same lesson, written out step by step
//
// Part 14, video 1 — overloaded methods
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called OverloadedMethods.
//    Leave the "package part14;" line and the "public class OverloadedMethods" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

//  creates the OverloadedMethods class
public class OverloadedMethods {
    // main method where the program starts running
    public static void main(String[] args) {
        // calls the add method with two numbers and saves the answer in x
        int x = add(1, 2);
        // prints the answer stored in x
        System.out.println(x);
        // calls the add method with three numbers and saves the answer in y
        int y = add(1, 2, 3);
        // prints the answer stored in y
        System.out.println(y);
        // calls the add method with four numbers and saves the answer in z
        int z = add(1, 2, 3, 4);
        // prints the answer stored in z
        System.out.println(z);
        // calls the add method with decimal numbers and saves the answer in d
        double d = add(1.0, 2.0, 3.0, 4.0);
        // prints the answer stored in d
        System.out.println(d);
    }

    //  first add method, which takes two integers
    static int add(int a, int b) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #1");
        // adds the two numbers together and returns the answer
        return a + b;
    }

    // second add method, which takes three integers
    static int add(int a, int b, int c) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #2");
        // adds all three numbers together and returns the answer
        return a + b + c;
    }

    // third add method, which takes four integers
    static int add(int a, int b, int c, int d) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #3");
        // adds all four numbers together and returns the answer
        return a + b + c + d;
    }

    // fourth add method, which takes two decimal numbers
    static double add(double a, double b) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #4");
        // adds the two decimal numbers together and returns the answer
        return a + b;
    }

    // fifth add method, which takes three decimal numbers
    static double add(double a, double b, double c) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #5");
        // adds all three decimal numbers together and returns the answer
        return a + b + c;
    }

    // sixth add method, which takes four decimal numbers
    static double add(double a, double b, double c, double d) {
        // prints which overloaded method is being used
        System.out.println("This is overloaded method #6");
        // adds all four decimal numbers together and returns the answer
        return a + b + c + d;
    }
}
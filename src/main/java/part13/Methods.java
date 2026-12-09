package part13;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=8874s
//        starts at about 2:27:54 — stop at about 2:39:30, when he says "those are methods"
// Guide: GUIDE.md in this folder, steps 1–11
//
// Part 13 — methods
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called Methods.
//    Leave the "package part13;" line and the "public class Methods" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the Methods class
public class Methods {
    //  main method where the program starts running
    public static void main(String[] args) {
        // creates a String variable to store a name
        String name = "Bro";
        // creates an integer variable to store an age
        int age = 21;

        // calls the hello method and sends it the name and age
        hello(name, age);

        // creates a variable with the number 3
        int x = 3;
        // creates another variable with the number 4
        int y = 4;

        // calls the add method and stores the answer in z
        int z = add(x, y);
        // prints the answer stored in z
        System.out.println(z);
        // calls the add method again and prints the answer
        System.out.println(add(x, y));
    }

    // creates a method that takes a name and age but does not return anything
    static void hello(String name, int age) {
        // prints a greeting using the name that was passed in
        System.out.println("Hello " + name);
        // prints the age that was passed into the method
        System.out.println("You are " + age);
    }

    // creates a method that takes two numbers and returns their sum
    static int add(int x, int y) {
        // adds the two numbers together and sends the answer back
        return x + y;
    }
}
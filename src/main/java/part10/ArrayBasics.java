package part10;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=6222s
//        starts at 1:43:42 — stop at about 1:49:45, at "so that's what an array is"
// Guide: GUIDE.md in this folder, steps 1–6
//
// Part 10 — arrays (many values in one variable)
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called ArrayBasics.
//    Leave the "package part10;" line and the class line alone. Type everything else.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the public ArrayBasics class.
public class ArrayBasics {
    // main method where the program starts running.
    public static void main(String[] args) {
        // creates an array that can hold up to 3 car names.
        String[] cars = new String[3];

        // Camaro in the first spot of the array.
        cars[0] = "Camaro";
        // Corvette in the second spot of the array.
        cars[1] = "Corvette";
        // Tesla in the third spot of the array.
        cars[2] = "Tesla";

        // prints the car name (Camaro) in the first spot.
        System.out.println(cars[0]);
        // prints the car name (Corvette) in the second spot.
        System.out.println(cars[1]);
        // prints the car name (Tesla) in the third spot.
        System.out.println(cars[2]);

        //  for loop goes through each spot in the cars array based off length.
        for (int i = 0; i < cars.length; i++) {
            // prints the car name at the current spot in the loop.
            System.out.println(cars[i]);
        }
    }
}
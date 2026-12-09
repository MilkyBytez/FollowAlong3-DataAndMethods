package part10;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=6651s
//        starts at 1:50:51 — stop at about 1:57:41, at "so that is the basics of 2D arrays"
// Guide: GUIDE.md in this folder, steps 7–11
//
// Part 10 — 2D arrays (an array of arrays: rows and columns)
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called TwoDArrays.
//    Leave the "package part10;" line and the class line alone. Type everything else.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the public TwoDArrays class.
public class TwoDArrays {
    // main method where the program starts running.
    public static void main(String[] args) {
        // creates a 2D array with three groups of car names.
        String[][] cars = {
                // cars in the first row.
                {"Camaro", "Corvette", "Silverado"},
                // cars in the second row.
                {"Mustang", "Ranger", "F-150"},
                // cars in the third row.
                {"Ferrari", "Lambo", "Tesla"}
        };

        // for loop goes through each row in the array.
        for (int i = 0; i < cars.length; i++) {
            // prints a blank line between each row.
            System.out.println();
            // for loop goes through each car in the current row.
            for (int j = 0; j < cars[i].length; j++) {
                // prints each car name with a space after it.
                System.out.print(cars[i][j] + " ");
            }
        }
    }
}
package part12;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=7922s
//        starts at about 2:12:02 — stop at about 2:16:20, when he says "that is ArrayLists in Java"
// Guide: GUIDE.md in this folder, steps 1–6
//
// Part 12 — ArrayList
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called ArrayLists.
//    Leave the "package part12;" line and the "public class ArrayLists" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

import java.util.ArrayList;

//  creates the ArrayLists class
public class ArrayLists {
    // main method where the program starts running
    public static void main(String[] args) {
        // creates an ArrayList that will hold food names
        ArrayList<String> food = new ArrayList<String>();

        // adds pizza to the list
        food.add("pizza");
        // adds hamburger to the list
        food.add("hamburger");
        // adds hotdog to the list
        food.add("hotdog");

        // loop goes through each item in the food list
        for (int i = 0; i < food.size(); i++) {
            // prints the food item at the current position
            System.out.println(food.get(i));
        }

        // changes the first item in the list from pizza to sushi
        food.set(0, "sushi");
        // This prints the updated food list.
        System.out.println(food);

        // removes the item at position 2 from the list
        food.remove(2);
        // prints the list after removing that item
        System.out.println(food);

        // removes everything from the food list
        food.clear();
        // prints the list after it has been cleared
        System.out.println(food);
    }
}
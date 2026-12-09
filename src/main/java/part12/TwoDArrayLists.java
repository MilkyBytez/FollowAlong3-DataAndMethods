package part12;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=8210s
//        starts at about 2:16:50 — stop at about 2:23:45, when he says "that's how two-dimensional ArrayLists work"
// Guide: GUIDE.md in this folder, steps 7–10
//
// Part 12 — 2D ArrayList
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called TwoDArrayLists.
//    Leave the "package part12;" line and the "public class TwoDArrayLists" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

import java.util.ArrayList;

// creates the TwoDArrayLists class
public class TwoDArrayLists {
    // main method where the program starts running
    public static void main(String[] args) {
        // creates an ArrayList to hold bakery items
        ArrayList<String> bakeryList = new ArrayList<String>();
        // adds pasta to the bakery list
        bakeryList.add("pasta");
        // adds garlic bread to the bakery list
        bakeryList.add("garlic bread");
        // adds donuts to the bakery list
        bakeryList.add("donuts");

        // creates an ArrayList to hold produce items
        ArrayList<String> produceList = new ArrayList<String>();
        // adds tomatoes to the produce list
        produceList.add("tomatoes");
        // adds zucchini to the produce list
        produceList.add("zucchini");
        // adds peppers to the produce list
        produceList.add("peppers");

        // creates an ArrayList to hold drinks
        ArrayList<String> drinksList = new ArrayList<String>();
        // adds soda to the drinks list
        drinksList.add("soda");
        // adds coffee to the drinks list
        drinksList.add("coffee");

        // prints everything in the bakery list
        System.out.println(bakeryList);
        //  prints the first item in the bakery list
        System.out.println(bakeryList.get(0));
        // prints everything in the drinks list
        System.out.println(drinksList);

        // creates an ArrayList that will hold other ArrayLists of strings
        ArrayList<ArrayList<String>> groceryList = new ArrayList<>();
        // adds the bakery list to the grocery list
        groceryList.add(bakeryList);
        // adds the produce list to the grocery list
        groceryList.add(produceList);
        // adds the drinks list to the grocery list
        groceryList.add(drinksList);

        // prints all the lists inside the grocery list
        System.out.println(groceryList);
        // prints the first list inside the grocery list
        System.out.println(groceryList.get(0));
        // prints the first item from the first list
        System.out.println(groceryList.get(0).get(0));
        // prints the second item from the third list
        System.out.println(groceryList.get(2).get(1));
    }
}
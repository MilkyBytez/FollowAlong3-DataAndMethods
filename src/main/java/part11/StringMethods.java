package part11;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=7095s
//        starts at about 1:58:15 — stop at about 2:03:35, when he says "those are a few of the more useful String methods"
// Guide: GUIDE.md in this folder, steps 1–10
//
// Part 11 — String methods
//
// SECTION A — FOLLOW ALONG: type the code from the video (or the guide) in this class.
//    His class is called Main. Yours is called StringMethods.
//    Leave the "package part11;" line and the "public class StringMethods" line alone.
//    Type everything else yourself.
//
// SECTION B — COMMENTS: when you finish, put a // comment ABOVE every line of code,
//    saying in YOUR OWN WORDS what that line does. The README shows an example.

// creates the public StringMethods class
public class StringMethods {
    // main method where the program starts running
    public static void main(String[] args) {
        // creates a String variable with the name Bro
        String name = "Bro";

        // checks if name matches Bro exactly and saves the answer with a true/false boolean
        boolean equalsResult = name.equals("Bro");
        // prints whether the two strings match Bro = Bro
        System.out.println(equalsResult);

        // checks if name matches bro with a lowercase b with true/false boolean
        boolean lowerResult = name.equals("bro");
        // prints whether the two strings match bro = Bro
        System.out.println(lowerResult);

        // checks if name matches bro without worrying about uppercase or lowercase letters with Ignore
        boolean ignoreResult = name.equalsIgnoreCase("bro");
        // prints whether the strings match
        System.out.println(ignoreResult);

        // gets the number of characters in name
        int lengthResult = name.length();
        // prints the length of the name
        System.out.println(lengthResult);

        // gets the character at position 0 in name.
        char charResult = name.charAt(0);
        // prints the character that was found
        System.out.println(charResult);

        // finds the position of the letter o in name (index)
        int indexResult = name.indexOf("o");
        // prints the position of that letter
        System.out.println(indexResult);

        // checks if name is empty or has no characters true or false
        boolean emptyResult = name.isEmpty();
        // prints whether the name is empty
        System.out.println(emptyResult);

        // changes all the letters in name to uppercase
        String upperResult = name.toUpperCase();
        // prints the name in uppercase
        System.out.println(upperResult);

        // changes all the letters in name to lowercase
        String lowerCaseResult = name.toLowerCase();
        // prints the name in lowercase.
        System.out.println(lowerCaseResult);

        // creates another String with extra white spaces around the word
        String spaced = "   Bro   ";
        // removes the extra white spaces from the beginning and end
        String trimResult = spaced.trim();
        // prints the original word with its extra spaces
        System.out.println("[" + spaced + "]");
        // prints the word after the extra spaces are removed
        System.out.println("[" + trimResult + "]");

        // replaces the letter o with the letter a
        String replaceResult = name.replace('o', 'a');
        // prints the updated word
        System.out.println(replaceResult);
    }
}
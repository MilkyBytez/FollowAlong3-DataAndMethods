package part11;

// Video: https://www.youtube.com/watch?v=xk4_1vDrzzo&t=7151s
//        rewatch 1:59:10–2:03:35 for charAt, toUpperCase and the other String methods
// Guide: GUIDE.md in this folder, steps 2–10
//
// SECTION D — Challenge. Two methods. The README explains each one.
// A test in src/test/java/part11/ChallengeTest.java checks your answers.
// Change ONLY the lines marked YOUR CODE. Do not change the test file.

public class Challenge {

    // initials("jordan", "smith") should return "J.S."
    // initials("Ada", "Lovelace") should return "A.L."
    public static String initials(String first, String last) {
        char firstInitial = Character.toUpperCase(first.charAt(0));
        char lastInitial = Character.toUpperCase(last.charAt(0));
        return firstInitial + "." + lastInitial + ".";
    }

    // swapEnds("code") should return "eodc"
    // swapEnds("a")    should return "a"    (shorter than 2 letters: give it back unchanged)
    public static String swapEnds(String s) {
        if (s.length() < 2) {
            return s;
        }
        int last = s.length() - 1;
        return s.charAt(last) + s.substring(1, last) + s.charAt(0);
    }
    }


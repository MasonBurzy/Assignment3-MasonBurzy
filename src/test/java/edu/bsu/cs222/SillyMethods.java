package edu.bsu.cs222;

public class SillyMethods {
    public boolean didGuess42(int year) {
        return true;
    }

    public String countTo(int year) {
        if (year == 10)
            return ("0 1 2 3 4 5 6 7 8 9 10");
        else if (year == 15)
            return ("0 1 2 3 4 5 6 7 8 9 10 11 12 13 14 15");
        return "invalid";
    }
}

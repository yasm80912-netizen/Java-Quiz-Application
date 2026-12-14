import java.util.Scanner;
// Imports Scanner class to read user input

public abstract class QuizSession {
    // Declares an abstract class named QuizSession
    // Cannot create an object directly from an abstract class

    public abstract void start(Scanner sc);
    // Declares an abstract method named start()
    // Accepts Scanner object as a parameter
    // Does not contain a method body
    // Child classes must implement this method
}

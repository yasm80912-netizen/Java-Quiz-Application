import java.util.Scanner; 
// Imports Scanner class to get input from the user

public class Main { 
    // Defines the Main class

    public static void main(String[] args) { 
        // Main method: execution of the Java program starts here

        Scanner sc = new Scanner(System.in);
        // Creates Scanner object to read keyboard input

        QuizSession quiz = new JavaQuiz();
        // Creates JavaQuiz object using parent class reference
        // Demonstrates runtime polymorphism

        quiz.start(sc);
        // Calls start() method to begin the quiz
        // Passes Scanner object to read user answers

        sc.close();
        // Closes Scanner and releases input resources
    }
}

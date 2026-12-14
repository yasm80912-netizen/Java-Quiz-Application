public abstract class Question {
    // Declares an abstract class named Question
    // Abstract classes cannot be instantiated directly

    protected String question;
    // Stores the question text
    // protected allows access from child classes

    protected String[] options;
    // Stores the multiple-choice options in a String array

    public Question(String question, String[] options) {
        // Constructor to initialize question and options

        this.question = question;
        // Assigns the received question to the instance variable

        this.options = options;
        // Assigns the received options to the instance variable
    }

    public void displayQuestion() {
        // Method to display the question and its options

        System.out.println(question);
        // Prints the question on the screen

        for (int i = 0; i < options.length; i++) {
            // Loops through all the available options

            System.out.println((i + 1) + ". " + options[i]);
            // Prints option number and option text
        }
    }

    public abstract boolean checkAnswer(int answer);
    // Declares an abstract method
    // Child classes must implement this method
    // Returns true if the answer is correct, otherwise false
}

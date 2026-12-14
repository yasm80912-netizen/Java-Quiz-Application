public class MultipleChoiceQuestion extends Question {
    // Creates MultipleChoiceQuestion class
    // Inherits properties and methods from Question class

    private int correctAnswer;
    // Stores the correct answer option number

    public MultipleChoiceQuestion(
        String question,
        String[] options,
        int correctAnswer
    ) {
        // Constructor to initialize the multiple-choice question

        super(question, options);
        // Calls the parent class constructor
        // Passes question and options to the Question class

        this.correctAnswer = correctAnswer;
        // Assigns the correct answer to the instance variable
    }

    @Override
    // Indicates that the parent class method is overridden

    public boolean checkAnswer(int answer) {
        // Checks whether the user's answer is correct

        return answer == correctAnswer;
        // Returns true if both answers are equal
        // Otherwise, returns false
    }
}

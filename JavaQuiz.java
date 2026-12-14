import java.util.*; // Imports utility classes such as Scanner and ArrayList

public class JavaQuiz extends QuizSession { // Creates JavaQuiz class inheriting QuizSession

    private ArrayList<Question> questions = new ArrayList<>();
    // Creates an ArrayList to store quiz questions

    public JavaQuiz() { // Constructor of JavaQuiz class

        questions.add(new MultipleChoiceQuestion(
            "Which language is used for Android development?", // Question
            new String[]{"HTML", "Java", "CSS", "SQL"}, // Four options
            2 // Correct answer option number
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which keyword creates an object in Java?",
            new String[]{"class", "static", "new", "void"},
            3 // Correct answer: new
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which loop executes at least once?",
            new String[]{"for", "while", "do-while", "if"},
            3 // Correct answer: do-while
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which method is the entry point of Java?",
            new String[]{"start()", "main()", "run()", "print()"},
            2 // Correct answer: main()
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which data type stores true or false?",
            new String[]{"int", "char", "boolean", "float"},
            3 // Correct answer: boolean
        ));
    }

    @Override // Indicates that this method overrides the parent class method
    public void start(Scanner sc) { // Starts the quiz and accepts Scanner input

        int score = 0; // Initializes the score to zero

        System.out.println("===== JAVA QUIZ APPLICATION =====");
        // Displays the quiz heading

        for (int i = 0; i < questions.size(); i++) {
            // Loops through all the questions

            System.out.println("\nQuestion " + (i + 1));
            // Displays the question number

            Question q = questions.get(i);
            // Gets the current question from the ArrayList

            q.displayQuestion();
            // Displays the question and its options

            System.out.print("Enter your answer (1-4): ");
            // Asks the user to enter an answer

            int answer; // Declares a variable to store the answer

            while (true) { // Repeats until valid input is entered

                if (sc.hasNextInt()) {
                    // Checks whether the input is an integer

                    answer = sc.nextInt();
                    // Reads the user's answer

                    if (answer >= 1 && answer <= 4) {
                        // Checks whether the answer is between 1 and 4
                        break; // Exits the while loop
                    }

                } else {
                    sc.next(); // Removes invalid non-integer input
                }

                System.out.print("Invalid input! Enter 1-4: ");
                // Displays an error message for invalid input
            }

            if (q.checkAnswer(answer)) {
                // Checks whether the selected answer is correct

                System.out.println("Correct Answer!");
                // Displays correct answer message

                score++; // Increases score by one

            } else {
                System.out.println("Wrong Answer!");
                // Displays wrong answer message
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        // Displays the result heading

        System.out.println("Total Questions: " + questions.size());
        // Displays the total number of questions

        System.out.println("Correct Answers: " + score);
        // Displays the number of correct answers

        System.out.println("Wrong Answers: " +
            (questions.size() - score));
        // Calculates and displays the wrong answers

        System.out.println("Final Score: " + score + "/" +
            questions.size());
        // Displays the final score

        if (score >= 4) {
            // Checks whether the score is 4 or more

            System.out.println("Excellent Performance!");

        } else if (score >= 2) {
            // Checks whether the score is between 2 and 3

            System.out.println("Good Try!");

        } else {
            // Executes if the score is below 2

            System.out.println("Keep Practicing!");
        }
    }
}

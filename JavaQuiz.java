
import java.util.*;

public class JavaQuiz extends QuizSession {

    private ArrayList<Question> questions = new ArrayList<>();

    public JavaQuiz() {

        questions.add(new MultipleChoiceQuestion(
            "Which language is used for Android development?",
            new String[]{"HTML", "Java", "CSS", "SQL"}, 2
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which keyword creates an object in Java?",
            new String[]{"class", "static", "new", "void"}, 3
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which loop executes at least once?",
            new String[]{"for", "while", "do-while", "if"}, 3
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which method is the entry point of Java?",
            new String[]{"start()", "main()", "run()", "print()"}, 2
        ));

        questions.add(new MultipleChoiceQuestion(
            "Which data type stores true or false?",
            new String[]{"int", "char", "boolean", "float"}, 3
        ));
    }

    @Override
    public void start(Scanner sc) {

        int score = 0;

        System.out.println("===== JAVA QUIZ APPLICATION =====");

        for (int i = 0; i < questions.size(); i++) {

            System.out.println("\nQuestion " + (i + 1));

            Question q = questions.get(i);
            q.displayQuestion();

            System.out.print("Enter your answer (1-4): ");

            int answer;

            while (true) {
                if (sc.hasNextInt()) {
                    answer = sc.nextInt();

                    if (answer >= 1 && answer <= 4) {
                        break;
                    }
                } else {
                    sc.next();
                }

                System.out.print("Invalid input! Enter 1-4: ");
            }

            if (q.checkAnswer(answer)) {
                System.out.println("Correct Answer!");
                score++;
            } else {
                System.out.println("Wrong Answer!");
            }
        }

        System.out.println("\n===== QUIZ RESULT =====");
        System.out.println("Total Questions: " + questions.size());
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
            (questions.size() - score));
        System.out.println("Final Score: " + score + "/" +
            questions.size());

        if (score >= 4) {
            System.out.println("Excellent Performance!");
        } else if (score >= 2) {
            System.out.println("Good Try!");
        } else {
            System.out.println("Keep Practicing!");
        }
    }
}

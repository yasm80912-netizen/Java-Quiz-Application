
public class MultipleChoiceQuestion extends Question {

    private int correctAnswer;

    public MultipleChoiceQuestion(
        String question,
        String[] options,
        int correctAnswer
    ) {
        super(question, options);
        this.correctAnswer = correctAnswer;
    }

    @Override
    public boolean checkAnswer(int answer) {
        return answer == correctAnswer;
    }
}

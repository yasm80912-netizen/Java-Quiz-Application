
public abstract class Question {

    protected String question;
    protected String[] options;

    public Question(String question, String[] options) {
        this.question = question;
        this.options = options;
    }

    public void displayQuestion() {
        System.out.println(question);

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + ". " + options[i]);
        }
    }

    public abstract boolean checkAnswer(int answer);
}

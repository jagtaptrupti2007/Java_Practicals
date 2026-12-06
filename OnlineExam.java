import java.util.Scanner;
// Abstract Base Class
abstract class Question {
    String question;
    String correctAnswer;
    // Constructor
    Question(String question, String correctAnswer) {
        this.question = question;
        this.correctAnswer = correctAnswer;
    }
    // Abstract methods
    abstract void displayQuestion();
    abstract boolean checkAnswer(String answer);
}
// MCQ Class
class MCQ extends Question {
    String option1, option2, option3, option4;
    MCQ(String question, String option1, String option2,
        String option3, String option4, String correctAnswer) {
        super(question, correctAnswer);
        this.option1 = option1;
        this.option2 = option2;
        this.option3 = option3;
        this.option4 = option4;
    }
    // Method Overriding
    void displayQuestion() {
        System.out.println(question);
        System.out.println("A. " + option1);
        System.out.println("B. " + option2);
        System.out.println("C. " + option3);
        System.out.println("D. " + option4);
    }
    boolean checkAnswer(String answer) {
        return answer.equalsIgnoreCase(correctAnswer);
    }
}
// True/False Class
class TrueFalse extends Question {
    TrueFalse(String question, String correctAnswer) {
        super(question, correctAnswer);
    }
    // Method Overriding
    void displayQuestion() {
        System.out.println(question);
        System.out.println("1. True");
        System.out.println("2. False");
    }
    boolean checkAnswer(String answer) {
        if (answer.equals("1")) {
            return correctAnswer.equalsIgnoreCase("true");
        }
        else if (answer.equals("2")) {
            return correctAnswer.equalsIgnoreCase("false");
        }
        return false;
    }
}
// Main Class
public class OnlineExam {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Creating question objects
        Question[] questions = new Question[4];
        questions[0] = new MCQ(
            "Which language is used for Java programming?",
            "Python", "Java", "C++", "HTML", "B"
        );
        questions[1] = new TrueFalse(
            "Java is an object-oriented programming language.",
            "true"
        );
        questions[2] = new MCQ(
            "Which keyword is used to inherit a class in Java?",
            "implements", "extends", "import", "package", "B"
        );
        questions[3] = new TrueFalse(
            "ArrayList is a part of Java Collection Framework.",
            "true"
        );
        int score = 0;
        System.out.println("================================");
        System.out.println("      ONLINE EXAMINATION");
        System.out.println("================================");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Each Question: 1 Mark");
        // Display and evaluate questions
        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQuestion " + (i + 1));
            questions[i].displayQuestion();

            while (true) {
                try {
                    System.out.print("Enter your answer: ");
                    String answer = sc.nextLine().trim();
                    if (answer.isEmpty()) {
                        throw new IllegalArgumentException(
                            "Answer cannot be empty!"
                        );
                    }
                    // Validate MCQ answer
                    if (questions[i] instanceof MCQ &&
                        !answer.matches("(?i)[A-D]")) {
                        throw new IllegalArgumentException(
                            "Please enter A, B, C or D!"
                        );
                    }
                    // Validate True/False answer
                    if (questions[i] instanceof TrueFalse &&
                        !answer.matches("[12]")) {
                        throw new IllegalArgumentException(
                            "Please enter 1 for True or 2 for False!"
                        );
                    }
                    // Polymorphism
                    if (questions[i].checkAnswer(answer)) {
                        System.out.println("Correct Answer!");
                        score++;
                    }
                    else {
                        System.out.println("Wrong Answer!");
                    }
                    break;
                }
                catch (IllegalArgumentException e) {
                    System.out.println("Invalid Input: "
                            + e.getMessage());
                }
            }
        }
        // Display result
        System.out.println("\n================================");
        System.out.println("        EXAM RESULT");
        System.out.println("================================");
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " +
                (questions.length - score));
        System.out.println("Final Score: " + score +
                "/" + questions.length);
        double percentage =
                (score * 100.0) / questions.length;
        System.out.println("Percentage: " + percentage + "%");
        if (percentage >= 40) {
            System.out.println("Result: PASS");
        }
        else {
            System.out.println("Result: FAIL");
        }
        System.out.println("\nThank you for attending the exam!");
        sc.close();
    }
}





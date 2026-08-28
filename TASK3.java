import java.util.Scanner;

public class TASK3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
            "Which language is used for Android development?",
            "Which keyword is used to create a class in Java?",
            "Which data type is used to store whole numbers?",
            "Which symbol is used to end a Java statement?",
            "Which method is the starting point of a Java program?"
        };

        String[][] options = {
            {"A. Java", "B. Python", "C. HTML", "D. CSS"},
            {"A. function", "B. class", "C. object", "D. define"},
            {"A. double", "B. String", "C. int", "D. boolean"},
            {"A. :", "B. .", "C. ;", "D. ,"},
            {"A. start()", "B. run()", "C. main()", "D. execute()"}
        };

        char[] correctAnswers = {'A', 'B', 'C', 'C', 'C'};

        int score = 0;
        int timeLimit = 10;

        System.out.println("================================");
        System.out.println("       JAVA QUIZ APPLICATION");
        System.out.println("================================");

        System.out.println("\nYou have " + timeLimit
                + " seconds for each question.");
        System.out.println("Enter A, B, C or D.\n");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("--------------------------------");
            System.out.println("Question " + (i + 1));
            System.out.println("--------------------------------");

            System.out.println(questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("\nYour answer: ");

            long startTime = System.currentTimeMillis();

            String answer = sc.nextLine().toUpperCase();

            long endTime = System.currentTimeMillis();

            long timeTaken = (endTime - startTime) / 1000;

            if (timeTaken > timeLimit) {
                System.out.println("Time's up! ❌");
                System.out.println("You took " + timeTaken + " seconds.");
            } 
            else if (answer.length() > 0 &&
                     answer.charAt(0) == correctAnswers[i]) {

                System.out.println("Correct! ✅");
                score++;

            } 
            else {
                System.out.println("Wrong answer! ❌");
                System.out.println("Correct answer: "
                        + correctAnswers[i]);
            }
        }

        System.out.println("\n================================");
        System.out.println("           QUIZ RESULT");
        System.out.println("================================");

        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: " + (questions.length - score));

        double percentage =
                ((double) score / questions.length) * 100;

        System.out.println("Percentage: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Result: Excellent! 🎉");
        } 
        else if (percentage >= 60) {
            System.out.println("Result: Good Job! 👍");
        } 
        else if (percentage >= 40) {
            System.out.println("Result: Keep Practicing! 💪");
        } 
        else {
            System.out.println("Result: Need More Practice.");
        }

        System.out.println("================================");

        sc.close();
    }
}
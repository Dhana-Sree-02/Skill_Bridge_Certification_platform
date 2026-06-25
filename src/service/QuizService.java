package service;

import dao.AssessmentDAO;
import dao.QuizResultDAO;
import models.Question;
import models.QuizResult;

import java.util.List;
import java.util.Scanner;

public class QuizService {

    public double conductQuiz(Scanner sc, String studentId, int courseId) {
        AssessmentDAO assessmentDAO = new AssessmentDAO();
        List<Question> questions = assessmentDAO.getQuestionsForCourse(courseId);

        if (questions.isEmpty()) {
            System.out.println("No quiz questions found for this course.");
            return 0.0;
        }

        int score = 0;
        System.out.println("\n--- Course Quiz ---");
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("Q" + (i + 1) + ". " + q.getQuestionText());
            System.out.println("1. " + q.getOption1());
            System.out.println("2. " + q.getOption2());
            System.out.println("3. " + q.getOption3());
            System.out.println("4. " + q.getOption4());
            System.out.print("Your Answer (1-4): ");
            int ans = sc.nextInt();
            sc.nextLine(); // Consume newline
            if (ans == q.getCorrectAnswer()) {
                score++;
            }
        }

        double percentage = (score * 100.0) / questions.size();
        System.out.println("\nQuiz Completed! You scored " + score + "/" + questions.size() + " (" + percentage + "%)");

        // Save result
        QuizResult result = new QuizResult(studentId, courseId, score, percentage);
        QuizResultDAO dao = new QuizResultDAO();
        dao.saveResult(result);

        return percentage;
    }
}
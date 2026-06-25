package service;

import java.util.Scanner;

public class AssessmentModule {

    public double conductAssessment(
            String studentId,
            int courseId) {

        Scanner sc =
                new Scanner(System.in);

        int score = 0;

        System.out.println(
                "\n===== JAVA QUIZ =====");

        System.out.println(
                "1. JVM stands for ?");

        System.out.println(
                "1.Java Virtual Machine");

        System.out.println(
                "2.Java Variable Method");

        System.out.println(
                "3.Java Version Manager");

        int ans =
                sc.nextInt();

        if(ans == 1) {

            score++;
        }

        double percentage =
                (score * 100.0);

        return percentage;
    }

    public void showLearningPath() {

        System.out.println(
                "\nLearning Path");

        System.out.println(
                "Java Programming");

        System.out.println(" ↓ ");

        System.out.println(
                "Object Oriented Programming");

        System.out.println(" ↓ ");

        System.out.println(
                "Data Structures");

        System.out.println(" ↓ ");

        System.out.println(
                "Algorithms");

        System.out.println(" ↓ ");

        System.out.println(
                "Artificial Intelligence");
    }
}
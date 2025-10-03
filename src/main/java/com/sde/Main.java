package com.sde;

import java.util.*;


class Question {
    private String question;
    private String[] options;
    private int correctAnswer;

    public Question(String question, String[] options, int correctAnswer) {
        this.question = question;
        this.options = options;
        this.correctAnswer = correctAnswer;
    }

    public String getQuestion() {
        return question;
    }

    public String[] getOptions() {
        return options;
    }

    public int getCorrectAnswer() {
        return correctAnswer;
    }
}


class Quiz {
    private List<Question> questions;
    private int score;

    public Quiz() {
        questions = new ArrayList<>();
        score = 0;
        loadQuestions();
    }


    private void loadQuestions() {
        questions.add(new Question(
                "What is the capital of France?",
                new String[]{"1. Berlin", "2. Paris", "3. Rome", "4. Madrid"},
                2
        ));
        questions.add(new Question(
                "Which language is used for Android development?",
                new String[]{"1. Swift", "2. Java", "3. Kotlin", "4. Python"},
                3
        ));
        questions.add(new Question(
                "Which company developed Java?",
                new String[]{"1. Microsoft", "2. Sun Microsystems", "3. Apple", "4. IBM"},
                2
        ));
        questions.add(new Question(
                "Which planet is known as the Red Planet?",
                new String[]{"1. Venus", "2. Mars", "3. Jupiter", "4. Saturn"},
                2
        ));
        questions.add(new Question(
                "Which data structure uses LIFO (Last In First Out)?",
                new String[]{"1. Queue", "2. Stack", "3. Array", "4. Linked List"},
                2
        ));
        questions.add(new Question(
                "Which keyword is used to inherit a class in Java?",
                new String[]{"1. implement", "2. super", "3. extends", "4. inherits"},
                3
        ));
        questions.add(new Question(
                "Which one is NOT a Java feature?",
                new String[]{"1. Object-Oriented", "2. Platform Independent", "3. Pointer Arithmetic", "4. Robust"},
                3
        ));
        questions.add(new Question(
                "Which of these is not a Java access modifier?",
                new String[]{"1. public", "2. private", "3. protected", "4. internal"},
                4
        ));
        questions.add(new Question(
                "Which collection class allows key-value pairs in Java?",
                new String[]{"1. Set", "2. Map", "3. List", "4. Queue"},
                2
        ));
        questions.add(new Question(
                "Which operator is used for multiplication in Java?",
                new String[]{"1. +", "2. x", "3. *", "4. %"},
                3
        ));
    }


    public void start() {
        Scanner sc = new Scanner(System.in);

        System.out.println("===== Welcome to the Online Quiz App =====");
        System.out.println("You will be given " + questions.size() + " questions.");
        System.out.println("Enter the option number (1-4) for your answer.\n");


        Collections.shuffle(questions);

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println("Q" + (i + 1) + ": " + q.getQuestion());

            for (String option : q.getOptions()) {
                System.out.println(option);
            }

            System.out.print("Your answer: ");
            int answer = sc.nextInt();

            if (answer == q.getCorrectAnswer()) {
                System.out.println("✅ Correct!\n");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer: " + q.getCorrectAnswer() + "\n");
            }
        }

        showResult();
    }


    private void showResult() {
        System.out.println("===== Quiz Finished =====");
        System.out.println("Your Score: " + score + "/" + questions.size());

        if (score == questions.size()) {
            System.out.println("🏆 Excellent! Perfect Score!");
        } else if (score >= questions.size() * 0.7) {
            System.out.println("👏 Great Job!");
        } else if (score >= questions.size() * 0.4) {
            System.out.println("🙂 Not bad, keep practicing!");
        } else {
            System.out.println("😢 Better luck next time!");
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Quiz quiz = new Quiz();
        quiz.start();
    }
}

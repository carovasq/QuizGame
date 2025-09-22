package org.example;

import java.util.*;

public class Main {
    static class Question {
        String text;
        String[] options;
        char answer;

        Question(String text, String[] options, char answer) {
            this.text = text;
            this.options = options;
            this.answer = answer;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<Question> questions = List.of(
                new Question(
                        "Which of these is NOT a programming language?",
                        new String[]{"A) Java", "B) Python", "C) HTML", "D) C++"},
                        'C'
                ),
                new Question(
                        "What does 'SQL' stand for?",
                        new String[]{
                                "A) Structured Query Language",
                                "B) Strong Question Line",
                                "C) Simple Quick Language",
                                "D) Server Query Logic"
                        },
                        'A'
                ),
                new Question(
                        "In cybersecurity, what does 'XSS' stand for?",
                        new String[]{
                                "A) Cross-Site Scripting",
                                "B) Extended Secure Shell",
                                "C) XML Secure Standard",
                                "D) Cross System Security"
                        },
                        'A'
                ),
                new Question(
                        "Which company originally developed the Java language?",
                        new String[]{
                                "A) Microsoft",
                                "B) Sun Microsystems",
                                "C) Oracle",
                                "D) IBM"
                        },
                        'B'
                ),
                new Question(
                        "What does 'OOP' stand for in programming?",
                        new String[]{
                                "A) Order of Process",
                                "B) Object-Oriented Programming",
                                "C) Optional Output Parsing",
                                "D) Operational Open Protocol"
                        },
                        'B'
                )
        );

        int score = 0;

        System.out.println("Welcome to the Quiz Game!");
        System.out.println("Answer the following questions:\n");

        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            System.out.println((i + 1) + ". " + q.text);
            for (String option : q.options) {
                System.out.println(option);
            }

            System.out.print("Your answer: ");
            String input = sc.nextLine().trim().toUpperCase();

            if (input.isEmpty()) {
                System.out.println("No answer given. Moving on...\n");
                continue;
            }

            char choice = input.charAt(0);

            if (choice == q.answer) {
                System.out.println("CORRECT!!\n");
                score++;
            } else {
                System.out.println("WRONG :( ...The correct answer was: " + q.answer + "\n");
            }
        }

        System.out.println("...YOUR FINAL SCORE: " + score + "/" + questions.size());
        sc.close();
    }
}

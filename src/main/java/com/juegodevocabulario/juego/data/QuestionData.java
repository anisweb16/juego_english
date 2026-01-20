package com.juegodevocabulario.juego.data;

import com.juegodevocabulario.juego.model.Question;

import java.util.List;

public class QuestionData {

    public static List<Question> getQuestions() {
        return List.of(
                new Question(
                        "Which keyword is used to create a class in Java?",
                        List.of("define", "class", "new", "object"),
                        1
                ),
                new Question(
                        "Which of these is a primitive data type?",
                        List.of("String", "Array", "int", "Object"),
                        2
                ),
                new Question(
                        "Which symbol is used to assign a value to a variable?",
                        List.of("==", "!=", "=", "=>"),
                        2
                ),
                new Question(
                        "Which keyword is used to create an object?",
                        List.of("class", "object", "new", "this"),
                        2
                ),
                new Question(
                        "What does String store?",
                        List.of("Numbers", "Boolean values", "Text", "Objects only"),
                        2
                ),
                new Question(
                        "Which loop repeats code while a condition is true?",
                        List.of("if", "for", "while", "switch"),
                        2
                ),
                new Question(
                        "Which operator means equal to?",
                        List.of("=", "==", "!=", "<="),
                        1
                ),
                new Question(
                        "Which keyword is used to return a value from a method?",
                        List.of("void", "break", "return", "continue"),
                        2
                ),
                new Question(
                        "Which access modifier makes a variable accessible only inside the class?",
                        List.of("public", "protected", "default", "private"),
                        3
                ),
                new Question(
                        "Which symbol starts a single-line comment in Java?",
                        List.of("/*", "<!--", "//", "##"),
                        2
                )
        );
    }
}

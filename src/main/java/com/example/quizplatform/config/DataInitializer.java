package com.example.quizplatform.config;

import com.example.quizplatform.model.Option;
import com.example.quizplatform.model.Question;
import com.example.quizplatform.model.Quiz;
import com.example.quizplatform.repository.OptionRepository;
import com.example.quizplatform.repository.QuestionRepository;
import com.example.quizplatform.repository.QuizRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private QuizRepository quizRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private OptionRepository optionRepository;

    @Override
    public void run(String... args) throws Exception {
        if (quizRepository.count() == 0) {
            Quiz quiz = new Quiz();
            quiz.setTitle("General Knowledge Quiz");
            quizRepository.save(quiz);

            List<Question> questions = new ArrayList<>();

            questions.add(createQuestion(quiz, "What is the capital of France?", 1,
                    new String[]{"Berlin", "Paris", "Madrid", "Rome"}));
            questions.add(createQuestion(quiz, "Which planet is known as the Red Planet?", 2,
                    new String[]{"Earth", "Venus", "Mars", "Jupiter"}));
            questions.add(createQuestion(quiz, "Who wrote 'Hamlet'?", 0,
                    new String[]{"William Shakespeare", "Charles Dickens", "Mark Twain", "Jane Austen"}));
            questions.add(createQuestion(quiz, "What is the largest ocean on Earth?", 3,
                    new String[]{"Atlantic Ocean", "Indian Ocean", "Arctic Ocean", "Pacific Ocean"}));
            questions.add(createQuestion(quiz, "What is the chemical symbol for gold?", 1,
                    new String[]{"Ag", "Au", "Pb", "Fe"}));
            questions.add(createQuestion(quiz, "Which country hosted the 2016 Summer Olympics?", 0,
                    new String[]{"Brazil", "China", "UK", "Russia"}));
            questions.add(createQuestion(quiz, "What is the tallest mountain in the world?", 2,
                    new String[]{"K2", "Kangchenjunga", "Mount Everest", "Lhotse"}));
            questions.add(createQuestion(quiz, "Who painted the Mona Lisa?", 1,
                    new String[]{"Vincent Van Gogh", "Leonardo da Vinci", "Pablo Picasso", "Claude Monet"}));
            questions.add(createQuestion(quiz, "What is the smallest prime number?", 0,
                    new String[]{"2", "1", "3", "0"}));
            questions.add(createQuestion(quiz, "Which gas do plants absorb from the atmosphere?", 2,
                    new String[]{"Oxygen", "Nitrogen", "Carbon Dioxide", "Hydrogen"}));

            questionRepository.saveAll(questions);
        }
    }

    private Question createQuestion(Quiz quiz, String text, int correctOptionIndex, String[] optionsText) {
        Question question = new Question();
        question.setQuiz(quiz);
        question.setText(text);
        question.setCorrectOptionIndex(correctOptionIndex);

        List<Option> options = new ArrayList<>();
        for (String optionText : optionsText) {
            Option option = new Option();
            option.setText(optionText);
            option.setQuestion(question);
            options.add(option);
        }
        question.setOptions(options);
        return question;
    }
}

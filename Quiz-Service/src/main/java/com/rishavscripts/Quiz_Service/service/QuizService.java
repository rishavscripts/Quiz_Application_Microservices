package com.rishavscripts.Quiz_Service.service;


import com.rishavscripts.Quiz_Service.feign.QuizInterface;
import com.rishavscripts.Quiz_Service.models.QuestionWrapper;
import com.rishavscripts.Quiz_Service.models.Quiz;
import com.rishavscripts.Quiz_Service.models.Response;
import com.rishavscripts.Quiz_Service.repository.QuizRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class QuizService {

    @Autowired
    private QuizRepo quizRepo;

    @Autowired
    QuizInterface quizInterface;

//    @Autowired
//    private Question question;
//    @Autowired
//    QuestionRepo questionRepo;

    public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
//        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category,numQ);
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        quiz.setQuestions(questions);
//        quizRepo.save(quiz);

        List<Integer> questions = quizInterface.getQuestionsForQuiz(category,numQ).getBody();
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        quiz.setQuestionIds(questions);
        quizRepo.save(quiz);


        return new ResponseEntity<>("Quiz Created Successfully",HttpStatus.CREATED);
    }


    public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
//        Optional<Quiz> quiz = quizRepo.findById(id);
//        List<Question> questionFromDB = quiz.get().getQuestions();
//        for (Question q : questionFromDB){
//            QuestionWrapper qw = new QuestionWrapper(q.getId(),q.getDifficulty_level(),q.getOption1(),q.getOption2(),q.getOption3(),q.getOption4(),q.getQuestiontitle(),q.getCategory());
//            questionsForUser.add(qw);
//        }


        List<QuestionWrapper> questionsForUser = new ArrayList<>();

        return new ResponseEntity<>(questionsForUser,HttpStatus.OK);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
//        Quiz quiz = quizRepo.findById(id).get();
//        List<Question> questions = quiz.getQuestions();
//        for(Response response: responses){
//            if (response.getUserAnswer().equals(questions.get(i).getRightanswer()))
//                score++;
//            i++;
//        }

        int score=0,i=0;
        return new ResponseEntity<>(score,HttpStatus.OK);
    }
}

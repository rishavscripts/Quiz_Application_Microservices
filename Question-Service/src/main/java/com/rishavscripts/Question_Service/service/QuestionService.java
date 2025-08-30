package com.rishavscripts.Question_Service.service;


import com.rishavscripts.Question_Service.models.Question;
import com.rishavscripts.Question_Service.models.QuestionWrapper;
import com.rishavscripts.Question_Service.models.Response;
import com.rishavscripts.Question_Service.repository.QuestionRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class QuestionService {
    @Autowired
    QuestionRepo questionRepo;

    public ResponseEntity<List<Question>> getAllQuestions(){
        try{
            return new ResponseEntity<>(questionRepo.findAll(), HttpStatus.OK) ;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new ArrayList<>(), HttpStatus.BAD_REQUEST) ;
    }

    public ResponseEntity<List<Question>> getAllQuestionsByCategory(String category) {

        try{
           return ResponseEntity.status(HttpStatus.OK).body(questionRepo.findByCategory(category));
        } catch (Exception e) {
            e.printStackTrace();
        }
        return new ResponseEntity<>(questionRepo.findByCategory(category), HttpStatus.BAD_REQUEST) ;
    }

    public ResponseEntity<String> addQuestion(Question question) {
        questionRepo.save(question);
        return  new ResponseEntity<>("Question Posted Successfully.",HttpStatus.CREATED) ;
    }

    public ResponseEntity<List<Integer>> getQuestionsForQuiz(String categoryName, Integer numQuestions) {
        List<Integer> questions = questionRepo.findRandomQuestionsByCategory(categoryName,numQuestions);
        return new ResponseEntity<>(questions,HttpStatus.OK);

    }

    public ResponseEntity<List<QuestionWrapper>> getQuestionsFromId(List<Integer> questionIds) {
        List<QuestionWrapper> wrappers = new ArrayList<>();
        List<Question> questions = new ArrayList<>();
        for(Integer id:questionIds){
            questions.add(questionRepo.findById(id).get());
        }
        for (Question question:questions){
            QuestionWrapper wrapper= new QuestionWrapper();
            wrapper.setId(question.getId());
            wrapper.setQuestiontitle(question.getQuestiontitle());
            wrapper.setOption1(question.getOption1());
            wrapper.setOption2(question.getOption2());
            wrapper.setOption2(question.getOption3());
            wrapper.setOption4(question.getOption4());
            wrapper.setCategory(question.getCategory());
            wrapper.setDifficulty_level(question.getDifficulty_level());
            wrappers.add(wrapper);
        }
        return new ResponseEntity<>(wrappers,HttpStatus.OK);
    }

    public ResponseEntity<Integer> getScore(List<Response> responses) {
        int right=0;
        for(Response response:responses){
            Question question= questionRepo.findById(response.getId()).get();
            if(response.getUserAnswer().equals(question.getRightanswer()))
                right++;
        }
        return new ResponseEntity<>(right,HttpStatus.OK);
    }
}

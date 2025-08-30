package com.rishavscripts.Quiz_Service.controller;


import com.rishavscripts.Quiz_Service.models.QuestionWrapper;
import com.rishavscripts.Quiz_Service.models.QuizDTO;
import com.rishavscripts.Quiz_Service.models.Response;
import com.rishavscripts.Quiz_Service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {

    @Autowired
    QuizService quizService;

    @PostMapping("create")
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO){
        //return new ResponseEntity<>("Quiz Created.", HttpStatus.OK);
        return quizService.createQuiz(quizDTO.getCategoryName(),quizDTO.getGetNumQ(),quizDTO.getGetTitle());
    }

    @GetMapping("get/{id}")
    public ResponseEntity<List<QuestionWrapper>> getQuizQuestion(@PathVariable Integer id){
       return quizService.getQuizQuestions(id);
    }
    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Response> responses){
        return quizService.calculateResult(id,responses);
    }

}

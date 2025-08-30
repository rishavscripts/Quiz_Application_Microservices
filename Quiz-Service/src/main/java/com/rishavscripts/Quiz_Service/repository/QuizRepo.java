package com.rishavscripts.Quiz_Service.repository;


import com.rishavscripts.Quiz_Service.models.Quiz;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface QuizRepo extends JpaRepository<Quiz,Integer> {


}

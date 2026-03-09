package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.exception.StudentNotFoundException;
import com.klu.exception.InvalidInputException;

@RestController
public class StudentController {

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id){

        if(id < 0){
            throw new InvalidInputException("Invalid Student ID");
        }

        if(id != 1){
            throw new StudentNotFoundException("Student not found");
        }

        return "Student ID: " + id + " Name: Jyothika";
    }
}
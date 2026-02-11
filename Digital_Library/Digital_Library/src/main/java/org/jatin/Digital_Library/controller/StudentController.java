package org.jatin.Digital_Library.controller;

import jakarta.validation.Valid;
import org.jatin.Digital_Library.Request.StudentCreationRequest;
import org.jatin.Digital_Library.response.StudentCreationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Student")

public class StudentController {
    @Autowired
    StudentService studentService;

    @PostMapping("/create/student")
    public ResponseEntity<StudentCreationResponse> createStudent(@Valid @RequestBody StudentCreationRequest studentCreationRequest){
        if(studentCreationRequest == null){
            StudentCreationResponse response = new StudentCreationResponse();
            response.setStatus("Invalid Request");
            response.setMessage("Request is blank/empty");
            return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
        }

        StudentCreationResponse studentCreationResponse = studentService.createStudent(studentCreationRequest);

        return  new ResponseEntity<>(studentCreationResponse, HttpStatus.OK);
    }
}

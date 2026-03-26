package com.logic.logic.controller;

import com.logic.logic.dto.StudentDto;
import com.logic.logic.entity.Student;
import com.logic.logic.repository.StudentRespository;
import com.logic.logic.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/student")
    public List<StudentDto> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping("/students/:{id}")
    public String getStudentById(@PathVariable Long id) {
        return "Path :"+ id;
    }
}

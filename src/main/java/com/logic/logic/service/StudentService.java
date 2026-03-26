package com.logic.logic.service;

import com.logic.logic.dto.StudentDto;
import com.logic.logic.entity.Student;

import java.util.List;

public interface StudentService {
    List<StudentDto> getAllStudents();
}

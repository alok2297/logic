package com.logic.logic.service.imp;

import com.logic.logic.dto.StudentDto;
import com.logic.logic.entity.Student;
import com.logic.logic.repository.StudentRespository;
import com.logic.logic.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentServiceImp implements StudentService {
    private final StudentRespository studentRespository;
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRespository.findAll();
        return students.stream().map(student -> new StudentDto(student.getId(), student.getName(), student.getEmail())).toList();
    }
}

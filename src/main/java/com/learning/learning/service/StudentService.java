package com.learning.learning.service;

import com.learning.learning.dto.AddStudentRequestDto;
import com.learning.learning.dto.StudentDto;

import java.util.List;
import java.util.Map;

public interface StudentService {
    List<StudentDto>  getAllStudents();
    StudentDto getStudentById(Long id);
    StudentDto createStudent(AddStudentRequestDto addStudentDto);
    void deleteStudent(Long id);

    StudentDto updateStudent(Long id, AddStudentRequestDto addStudentDto);

    StudentDto updatePartialStudent(Long id, Map<String, Object> updates);
}

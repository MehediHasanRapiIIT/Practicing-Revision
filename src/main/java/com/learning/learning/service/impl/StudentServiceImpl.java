package com.learning.learning.service.impl;

import com.learning.learning.dto.AddStudentRequestDto;
import com.learning.learning.dto.StudentDto;
import com.learning.learning.entity.Student;
import com.learning.learning.repository.StudentRepository;
import com.learning.learning.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    @Override
    public List<StudentDto> getAllStudents() {
        List<Student> students = studentRepository.findAll();
        List<StudentDto> studentDtosList = students
                .stream()
                .map(student ->
                        new StudentDto(student.getId()
                                , student.getName()
                                , student.getEmail())).toList();
        return studentDtosList;
    }

    @Override
    public StudentDto getStudentById(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));
        StudentDto studentDto = modelMapper.map(student, StudentDto.class);
        return studentDto;
    }

    @Override
    public StudentDto createStudent(AddStudentRequestDto addStudentDto) {

        Student newStudent = modelMapper.map(addStudentDto, Student.class);
        Student savedStudent = studentRepository.save(newStudent);
        return modelMapper.map(savedStudent, StudentDto.class);

    }

    @Override
    public void deleteStudent(Long id) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));
        studentRepository.delete(student);
    }

    @Override
    public StudentDto updateStudent(Long id, AddStudentRequestDto addStudentDto) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));
        modelMapper.map(addStudentDto, student);
        Student updatedStudent = studentRepository.save(student);
        return modelMapper.map(updatedStudent, StudentDto.class);
    }

    @Override
    public StudentDto updatePartialStudent(Long id, Map<String, Object> updates) {
        Student student = studentRepository.findById(id).orElseThrow(()-> new IllegalArgumentException("Student not found"));
        updates.forEach( (field,value) ->{
            switch (field){
                case "name":
                    student.setName((String) value);
                    break;
                case "email":
                    student.setEmail((String) value);
                    break;
                default:
                    throw new IllegalArgumentException("Invalid field: " + field);
            }
        });
        Student saveStudent = studentRepository.save(student);
        return modelMapper.map(saveStudent, StudentDto.class);
    }


}

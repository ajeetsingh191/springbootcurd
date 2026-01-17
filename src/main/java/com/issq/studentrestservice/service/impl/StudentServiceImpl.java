package com.issq.studentrestservice.service.impl;

import com.ajeet.entities.Student;
import com.ajeet.repositories.StudentRepository;
import com.issq.studentrestservice.response.StudentResponse;
import com.issq.studentrestservice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class StudentServiceImpl implements StudentService {

    @Autowired
    private StudentRepository studentRepository;


    @Override
    public List<StudentResponse> getAllStudents() {
        List<StudentResponse> studentResponses = new ArrayList<>();
        studentRepository.findAll().forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    @Transactional
    public StudentResponse add(StudentResponse studentResponse) {
        // get the student from the response and save it to the database
        Student student = new Student(studentResponse);
        Student save = studentRepository.save(student);
        studentResponse.setId(save.getId());
        return studentResponse;
    }

    @Override
    public List<StudentResponse> getAllStudentsByFirstName(String firstName) {
        List<Student> students = studentRepository.findByFirstName(firstName);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getAllStudentsByFirstNameAndLastName(String firstName, String lastName) {
       // List<Student> students = studentRepository.findByFirstNameAndLastName(firstName, lastName);
        List<Student> students = studentRepository.getByFirstNameAndLastName(lastName, firstName);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getAllStudentsByFirstNameOrLastName(String firstName, String lastName) {
        List<Student> students = studentRepository.findByFirstNameOrLastName(firstName, lastName);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getAllStudentsByFirstNameIn(List<String> fistNames) {
        List<Student> students = studentRepository.findByFirstNameIn(fistNames);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getAllStudentsByPaginations(int pageNo, int pageSize) {

        Pageable pageable = PageRequest.of(pageNo-1, pageSize);
        List<Student> students = studentRepository.findAll(pageable).getContent();
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getAllStudentsBySorting() {
        Sort sort = Sort.by(Sort.Direction.DESC, "firstName","lastName","email");
        List<Student> students = studentRepository.findAll(sort);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getByFirstNameContains(String firstName) {
        List<Student> students = studentRepository.findByFirstNameContains(firstName);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    public List<StudentResponse> getByFirstNameStartsWith(String firstName) {
        List<Student> students = studentRepository.findByFirstNameStartsWith(firstName);
        List<StudentResponse> studentResponses = new ArrayList<>();
        students.forEach(student -> {
            StudentResponse studentResponse = new StudentResponse(student);
            studentResponses.add(studentResponse);
        });

        return studentResponses;
    }

    @Override
    @Transactional
    public void updateFirstName(Long id, String firstName) {

        studentRepository.updateFirstName(id,firstName);
    }

    @Override
    public Integer deleteByFirstName(String firstName) {
        return 0;
    }


}

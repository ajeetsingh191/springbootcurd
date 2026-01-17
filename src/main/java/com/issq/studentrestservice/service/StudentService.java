package com.issq.studentrestservice.service;

import com.issq.studentrestservice.response.StudentResponse;

import java.util.List;

public interface StudentService {

    List<StudentResponse> getAllStudents();

    StudentResponse add(StudentResponse studentResponse);

    List<StudentResponse> getAllStudentsByFirstName(String firstName);

    List<StudentResponse> getAllStudentsByFirstNameAndLastName(String firstName, String lastName);

    List<StudentResponse> getAllStudentsByFirstNameOrLastName(String firstName, String lastName);

    List<StudentResponse> getAllStudentsByFirstNameIn(List<String> fistNames);

    List<StudentResponse> getAllStudentsByPaginations(int pageNo, int pageSize);

    List<StudentResponse> getAllStudentsBySorting();

    List<StudentResponse> getByFirstNameContains(String firstName);

    List<StudentResponse> getByFirstNameStartsWith(String firstName);

    void updateFirstName(Long id, String firstName);

    Integer deleteByFirstName(String firstName);
}

package com.issq.studentrestservice.controller;

import com.issq.studentrestservice.response.FistNameInQuery;
import com.issq.studentrestservice.response.StudentResponse;
import com.issq.studentrestservice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping
    public ResponseEntity<List<StudentResponse>> getAllStudents() {

        return new ResponseEntity<>(studentService.getAllStudents(), HttpStatus.OK);
    }

    @GetMapping("/byFirstName")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstName(@RequestParam String firstName) {

        return new ResponseEntity<>(studentService.getAllStudentsByFirstName(firstName), HttpStatus.OK);
    }

    @GetMapping("/byFirstNameAndLastName")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstNameAndLastName(@RequestParam String firstName,@RequestParam String lastName) {

        return new ResponseEntity<>(studentService.getAllStudentsByFirstNameAndLastName(firstName,lastName), HttpStatus.OK);
    }

    @GetMapping("/byFirstNameOrLastName")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstNameOrLastName(@RequestParam String firstName,@RequestParam String lastName) {

        return new ResponseEntity<>(studentService.getAllStudentsByFirstNameOrLastName(firstName,lastName), HttpStatus.OK);
    }

    @GetMapping("/byFirstNameIn")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstNameIn(@RequestBody FistNameInQuery fistNameInQuery) {

        return new ResponseEntity<>(studentService.getAllStudentsByFirstNameIn(fistNameInQuery.getFistNames()), HttpStatus.OK);
    }

    @GetMapping("/byPagination")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByPagination(@RequestParam int pageNo,@RequestParam int pageSize) {

        return new ResponseEntity<>(studentService.getAllStudentsByPaginations(pageNo,pageSize), HttpStatus.OK);
    }

    @GetMapping("/bySorting")
    public ResponseEntity<List<StudentResponse>> getAllStudentsBySorting() {

        return new ResponseEntity<>(studentService.getAllStudentsBySorting(), HttpStatus.OK);
    }

    @GetMapping("/findByFirstName/like/{firstName}")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstNameLike(@PathVariable String firstName) {

        return new ResponseEntity<>(studentService.getByFirstNameContains(firstName), HttpStatus.OK);
    }

    @GetMapping("/findByFirstName/startsWith/{firstName}")
    public ResponseEntity<List<StudentResponse>> getAllStudentsByFirstNameStartsWith(@PathVariable String firstName) {

        return new ResponseEntity<>(studentService.getByFirstNameStartsWith(firstName), HttpStatus.OK);
    }

    @PostMapping("/save")
    public ResponseEntity<StudentResponse> saveStudent(@RequestBody StudentResponse studentResponse) {

        return new ResponseEntity<>(studentService.add(studentResponse), HttpStatus.CREATED);
    }

    @PutMapping("/updateFirstName/{id}/{firstName}")
    public ResponseEntity<String> updateFirstName(@PathVariable Long id, @PathVariable String firstName) {

        studentService.updateFirstName(id,firstName);
        return new ResponseEntity<>("updated successfully..", HttpStatus.OK);
    }
}

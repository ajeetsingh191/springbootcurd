package com.issq.studentrestservice.response;

import com.ajeet.entities.Student;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
public class StudentResponse {

    private String firstName;
    private String lastName;
    private String email;
    private Long id;

    public StudentResponse(Student student) {
        this.email = student.getEmail();
        this.firstName = student.getFirstName();
        this.lastName = student.getLastName();
        this.id = student.getId();
    }

}

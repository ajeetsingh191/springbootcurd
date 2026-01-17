package com.ajeet.entities;

import com.issq.studentrestservice.response.StudentResponse;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@Setter
@Getter
@Entity
@Table(name = "student")
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    public Student(StudentResponse studentResponse)
    {
        this.id = studentResponse.getId();
        this.email = studentResponse.getEmail();
        this.firstName = studentResponse.getFirstName();
        this.lastName = studentResponse.getLastName();
    }
}

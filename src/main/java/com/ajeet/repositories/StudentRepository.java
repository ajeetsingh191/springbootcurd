package com.ajeet.repositories;

import com.ajeet.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByFirstName(String fistName);

    List<Student> findByFirstNameAndLastName(String firstName, String lastName);

    List<Student> findByFirstNameOrLastName(String firstName, String lastName);

    List<Student> findByFirstNameIn(List<String> fistNames);

    List<Student> findByFirstNameContains(String firstName);

    List<Student> findByFirstNameStartsWith(String firstName);

    @Query(value = "From Student where firstName = :firstName and lastName = :lastName")
    List<Student> getByFirstNameAndLastName(String lastName, String firstName);


    @Modifying
    @Query(value = "Update Student set firstName = :firstName where id = :id")
    void updateFirstName(Long id, String firstName);

    @Modifying
    @Query(value = "Delete from Student where firstName = :firstName")
    Integer deleteByFirstName(String firstName);
}

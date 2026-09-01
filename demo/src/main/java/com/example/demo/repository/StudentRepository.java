package com.example.demo.repository; 
import java.util.List; // This is the repository for the student. It extends JpaRepository, which provides basic CRUD operations for the student. It also allows us to use the database to store the students instead of a dynamic array list in the controller.

import org.springframework.data.jpa.repository.JpaRepository;   // This annotation allows us to write custom queries for the database. It is used in the StudentRepository interface to define a custom query for finding students by their major.
import org.springframework.data.jpa.repository.Query; // This is the repository for the student. It extends JpaRepository, which provides basic CRUD operations for the student. It also allows us to use the database to store the students instead of a dynamic array list in the controller.

import com.example.demo.model.Student;
public interface StudentRepository extends JpaRepository<Student, Integer> {
    @Query(value = "SELECT target_role, COUNT(*) AS total FROM student GROUP BY target_role", nativeQuery = true) // This is a custom query that counts the number of students for each target role. It groups the students by their target role and returns the target role and the count of students for that role. The result is a list of objects, where each object is an array containing the target role and the count of students for that role.
    List<Object[]> countStudentsByTargetRole(); // This is a custom query that counts the number of students for each target role. It groups the students by their target role and returns the target role and the count of students for that role. The result is a list of objects, where each object is an array containing the target role and the count of students for that role.
    
}

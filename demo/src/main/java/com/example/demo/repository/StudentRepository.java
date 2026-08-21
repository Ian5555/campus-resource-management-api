package com.example.demo.repository; 
import org.springframework.data.jpa.repository.JpaRepository; // This is the repository for the student. It extends JpaRepository, which provides basic CRUD operations for the student. It also allows us to use the database to store the students instead of a dynamic array list in the controller.

import com.example.demo.model.Student;
// This is the repository for the student. It extends JpaRepository, which provides basic CRUD operations for the student. It also allows us to use the database to store the students instead of a dynamic array list in the controller.
// If this line of code was deleted and the StudentRepository interface didn't extend JpaRepository, we would have to implement all the CRUD operations ourselves, which would be a lot of work and would make the code more complex. By extending JpaRepository, we can use the built-in methods for CRUD operations and focus on the business logic in the controller instead of worrying about how to interact with the database.
public interface StudentRepository extends JpaRepository<Student, Integer> {
    
}

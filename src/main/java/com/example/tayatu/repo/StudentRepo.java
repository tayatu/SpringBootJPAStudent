package com.example.tayatu.repo;

import com.example.tayatu.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.SequencedCollection;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {
//    @Query("SELECT s FROM Student s WHERE s.name = ?1")
    @Query("SELECT s FROM Student s WHERE s.name = :name")
    List<Student> findByName(@Param("name") String Name);



    List<Student> findByMarks( int marks);


    @Query("select s from Student s where s.marks> :marks")
    List<Student> findByMarksGreaterThanSeventy (@Param("marks") int marks);

    List<Student> findByMarksGreaterThan(int i);
}

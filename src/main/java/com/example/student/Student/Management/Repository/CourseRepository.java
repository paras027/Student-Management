package com.example.student.Student.Management.Repository;

import com.example.student.Student.Management.Entity.CoursesEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository extends JpaRepository<CoursesEntity,Integer> {
}

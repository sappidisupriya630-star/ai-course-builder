package com.yourname.ai_course_builder.repository;

import com.yourname.ai_course_builder.model.Course;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {
}
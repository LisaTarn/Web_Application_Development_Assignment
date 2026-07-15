package com.example.Assignment0.repository;

import com.example.Assignment0.model.Course;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CourseRepository extends JpaRepository<Course, Long> {

    Page<Course> findByCategoryIgnoreCase(String category, Pageable pageable);

    Page<Course> findByLevelIgnoreCase(String level, Pageable pageable);

    Page<Course> findByCategoryIgnoreCaseAndLevelIgnoreCase(
            String category,
            String level,
            Pageable pageable
    );
}

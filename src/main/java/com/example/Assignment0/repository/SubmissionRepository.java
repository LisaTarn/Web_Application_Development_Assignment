package com.example.Assignment0.repository;

import com.example.Assignment0.model.Submission;
import com.example.Assignment0.model.Assignment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {

    List<Submission> findByAssignment(Assignment assignment);
}

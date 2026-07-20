package com.example.Assignment0.service;

import com.example.Assignment0.model.Assignment;
import com.example.Assignment0.model.Course;
import com.example.Assignment0.model.Submission;
import com.example.Assignment0.repository.AssignmentRepository;
import com.example.Assignment0.repository.CourseRepository;
import com.example.Assignment0.repository.SubmissionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AssignmentService {

    private final AssignmentRepository assignmentRepository;
    private final CourseRepository courseRepository;
    private final SubmissionRepository submissionRepository;

    public AssignmentService(AssignmentRepository assignmentRepository,
                             CourseRepository courseRepository,
                             SubmissionRepository submissionRepository) {
        this.assignmentRepository = assignmentRepository;
        this.courseRepository = courseRepository;
        this.submissionRepository = submissionRepository;
    }


    public List<Assignment> getAssignmentsForCourse(Long courseId) {
        return assignmentRepository.findByCourseId(courseId);
    }

    public Assignment getAssignment(Long id) {
        return assignmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Assignment not found"));
    }

    public Assignment createAssignment(Long courseId, Assignment assignment) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found"));

        assignment.setCourse(course);
        return assignmentRepository.save(assignment);
    }

    public Assignment updateAssignment(Long id, Assignment updated) {
        Assignment existing = getAssignment(id);

        existing.setTitle(updated.getTitle());
        existing.setInstructions(updated.getInstructions());
        existing.setDueDate(updated.getDueDate());
        existing.setMaxPoints(updated.getMaxPoints());

        return assignmentRepository.save(existing);
    }

    public void deleteAssignment(Long id) {
        assignmentRepository.deleteById(id);
    }


    public Submission createSubmission(Long assignmentId, Submission submission) {
        Assignment assignment = getAssignment(assignmentId);

        submission.setAssignment(assignment);
        submission.setSubmittedAt(LocalDateTime.now());

        return submissionRepository.save(submission);
    }

    public List<Submission> getSubmissionsForAssignment(Long assignmentId) {
        Assignment assignment = getAssignment(assignmentId);
        return submissionRepository.findByAssignment(assignment);
    }

    public Submission getSubmission(Long id) {
        return submissionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Submission not found"));
    }

    public Submission gradeSubmission(Long submissionId, Integer grade, String feedback) {
        Submission submission = getSubmission(submissionId);

        submission.setGrade(grade);
        submission.setFeedback(feedback);

        return submissionRepository.save(submission);
    }
}

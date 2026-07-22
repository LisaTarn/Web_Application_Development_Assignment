package com.example.Assignment0.controller;

import com.example.Assignment0.model.Assignment;
import com.example.Assignment0.model.Submission;
import com.example.Assignment0.service.AssignmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Comparator;
import java.util.List;

@Controller
@RequestMapping("/assignments")
public class AssignmentDetailController {

    private final AssignmentService assignmentService;

    public AssignmentDetailController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // Assignment Detail Page
    @GetMapping("/{id}")
    public String viewAssignment(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.getAssignment(id);
        model.addAttribute("assignment", assignment);
        return "assignment-detail";
    }

    // Edit Assignment (form)
    @GetMapping("/{id}/edit")
    public String editAssignmentForm(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.getAssignment(id);
        model.addAttribute("assignment", assignment);
        return "assignment-edit";
    }

    // Edit Assignment (submit)
    @PostMapping("/{id}/edit")
    public String editAssignment(@PathVariable Long id,
                                 @ModelAttribute Assignment updatedAssignment,
                                 Model model) {

        // --- VALIDATION ---
        if (updatedAssignment.getTitle() == null || updatedAssignment.getTitle().trim().isEmpty()) {
            model.addAttribute("error", "Title is required.");
            model.addAttribute("assignment", updatedAssignment);
            return "assignment-edit";
        }

        if (updatedAssignment.getInstructions() == null || updatedAssignment.getInstructions().trim().isEmpty()) {
            model.addAttribute("error", "Instructions are required.");
            model.addAttribute("assignment", updatedAssignment);
            return "assignment-edit";
        }

        if (updatedAssignment.getDueDate() == null) {
            model.addAttribute("error", "Due date is required.");
            model.addAttribute("assignment", updatedAssignment);
            return "assignment-edit";
        }

        assignmentService.updateAssignment(id, updatedAssignment);
        return "redirect:/assignments/" + id;
    }

    // Delete Assignment (confirm page)
    @GetMapping("/{id}/delete")
    public String deleteAssignmentConfirm(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.getAssignment(id);
        model.addAttribute("assignment", assignment);
        return "assignment-delete";
    }

    // Delete Assignment (submit)
    @PostMapping("/{id}/delete")
    public String deleteAssignment(@PathVariable Long id) {
        Assignment assignment = assignmentService.getAssignment(id);
        Long courseId = assignment.getCourse().getId();

        assignmentService.deleteAssignment(id);

        return "redirect:/courses/" + courseId + "/assignments";
    }

    // Student Submission Form
    @GetMapping("/{id}/submit")
    public String submitForm(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.getAssignment(id);

        Submission submission = new Submission();
        submission.setStudentName("Demo Student"); // placeholder

        model.addAttribute("assignment", assignment);
        model.addAttribute("submission", submission);

        return "submission-form";
    }

    // Student Submission Submit (with validation)
    @PostMapping("/{id}/submit")
    public String submitAssignment(@PathVariable Long id,
                                   @ModelAttribute Submission formSubmission,
                                   Model model) {

        Assignment assignment = assignmentService.getAssignment(id);

        // --- VALIDATION ---
        if (formSubmission.getStudentName() == null || formSubmission.getStudentName().trim().isEmpty()) {
            model.addAttribute("error", "Student name is required.");
            model.addAttribute("assignment", assignment);
            model.addAttribute("submission", formSubmission);
            return "submission-form";
        }

        if (formSubmission.getTextResponse() == null || formSubmission.getTextResponse().trim().isEmpty()) {
            model.addAttribute("error", "Submission text is required.");
            model.addAttribute("assignment", assignment);
            model.addAttribute("submission", formSubmission);
            return "submission-form";
        }

        MultipartFile file = formSubmission.getFile();
        if (file != null && file.isEmpty()) {
            model.addAttribute("error", "Uploaded file cannot be empty.");
            model.addAttribute("assignment", assignment);
            model.addAttribute("submission", formSubmission);
            return "submission-form";
        }

        // --- CREATE NEW Submission ---
        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudentName(formSubmission.getStudentName());
        submission.setTextResponse(formSubmission.getTextResponse());
        submission.setSubmittedAt(LocalDateTime.now());

        // --- FILE UPLOAD ---
        if (file != null && !file.isEmpty()) {
            try {
                String uploadDir = "uploads/";
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);

                Files.createDirectories(filePath.getParent());
                Files.write(filePath, file.getBytes());

                submission.setFileUrl("/uploads/" + fileName);

            } catch (IOException e) {
                model.addAttribute("error", "File upload failed. Please try again.");
                model.addAttribute("assignment", assignment);
                model.addAttribute("submission", formSubmission);
                return "submission-form";
            }
        }

        assignmentService.createSubmission(id, submission);

        return "redirect:/assignments/" + id;
    }

    // Instructor Grading Page (with sorting)
    @GetMapping("/{id}/grade")
    public String gradePage(@PathVariable Long id,
                            @RequestParam(required = false) String sort,
                            Model model) {

        Assignment assignment = assignmentService.getAssignment(id);
        List<Submission> submissions = assignmentService.getSubmissionsForAssignment(id);

        // --- SORTING ---
        if ("graded".equals(sort)) {
            submissions.sort(Comparator.comparing(s -> s.getGrade() == null));
        } else if ("newest".equals(sort)) {
            submissions.sort(Comparator.comparing(Submission::getSubmittedAt).reversed());
        }

        model.addAttribute("assignment", assignment);
        model.addAttribute("submissions", submissions);

        return "grade-submissions";
    }

    // Grade a Single Submission (with per-field validation)
    @PostMapping("/submissions/{submissionId}/grade")
    public String gradeSubmission(@PathVariable Long submissionId,
                                  @RequestParam(required = false) Integer grade,
                                  @RequestParam(required = false) String feedback,
                                  Model model) {

        Submission submission = assignmentService.getSubmission(submissionId);
        Assignment assignment = submission.getAssignment();

        // --- VALIDATION ---
        if (grade == null) {
            model.addAttribute("error", "Grade is required.");
            model.addAttribute("fieldError", "grade");
            model.addAttribute("errorSubmissionId", submissionId);
            model.addAttribute("assignment", assignment);
            model.addAttribute("submissions", assignmentService.getSubmissionsForAssignment(assignment.getId()));
            return "grade-submissions";
        }

        if (grade < 0 || grade > assignment.getMaxPoints()) {
            model.addAttribute("error", "Grade must be between 0 and " + assignment.getMaxPoints());
            model.addAttribute("fieldError", "grade");
            model.addAttribute("errorSubmissionId", submissionId);
            model.addAttribute("assignment", assignment);
            model.addAttribute("submissions", assignmentService.getSubmissionsForAssignment(assignment.getId()));
            return "grade-submissions";
        }

        if (feedback == null || feedback.trim().isEmpty()) {
            model.addAttribute("error", "Feedback is required.");
            model.addAttribute("fieldError", "feedback");
            model.addAttribute("errorSubmissionId", submissionId);
            model.addAttribute("assignment", assignment);
            model.addAttribute("submissions", assignmentService.getSubmissionsForAssignment(assignment.getId()));
            return "grade-submissions";
        }

        assignmentService.gradeSubmission(submissionId, grade, feedback);

        return "redirect:/assignments/" + assignment.getId() + "/grade";
    }
}

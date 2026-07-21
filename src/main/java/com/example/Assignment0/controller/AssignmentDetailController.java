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
                                 @ModelAttribute Assignment updatedAssignment) {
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

    // ⭐⭐⭐ FIXED — Student Submission Submit ⭐⭐⭐
    @PostMapping("/{id}/submit")
    public String submitAssignment(@PathVariable Long id,
                                   @ModelAttribute Submission formSubmission) {

        Assignment assignment = assignmentService.getAssignment(id);

        // Create a NEW Submission (critical fix)
        Submission submission = new Submission();
        submission.setAssignment(assignment);
        submission.setStudentName(formSubmission.getStudentName());
        submission.setTextResponse(formSubmission.getTextResponse());
        submission.setSubmittedAt(LocalDateTime.now());

        MultipartFile file = formSubmission.getFile();

        if (file != null && !file.isEmpty()) {
            try {
                String uploadDir = "uploads/";
                String fileName = System.currentTimeMillis() + "_" + file.getOriginalFilename();
                Path filePath = Paths.get(uploadDir + fileName);

                Files.createDirectories(filePath.getParent());
                Files.write(filePath, file.getBytes());

                submission.setFileUrl("/uploads/" + fileName);

            } catch (IOException e) {
                throw new RuntimeException("File upload failed", e);
            }
        }

        // Save the NEW submission
        assignmentService.createSubmission(id, submission);

        return "redirect:/assignments/" + id;
    }

    // Instructor Grading Page
    @GetMapping("/{id}/grade")
    public String gradePage(@PathVariable Long id, Model model) {
        Assignment assignment = assignmentService.getAssignment(id);
        List<Submission> submissions = assignmentService.getSubmissionsForAssignment(id);

        model.addAttribute("assignment", assignment);
        model.addAttribute("submissions", submissions);

        return "grade-submissions";
    }

    // Grade a Single Submission
    @PostMapping("/submissions/{submissionId}/grade")
    public String gradeSubmission(@PathVariable Long submissionId,
                                  @RequestParam Integer grade,
                                  @RequestParam String feedback) {

        Submission submission = assignmentService.gradeSubmission(submissionId, grade, feedback);
        Long assignmentId = submission.getAssignment().getId();

        return "redirect:/assignments/" + assignmentId + "/grade";
    }
}

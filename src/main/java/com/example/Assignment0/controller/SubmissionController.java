package com.example.Assignment0.controller;

import com.example.Assignment0.model.Submission;
import com.example.Assignment0.service.AssignmentService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/submissions")
public class SubmissionController {

    private final AssignmentService assignmentService;

    public SubmissionController(AssignmentService assignmentService) {
        this.assignmentService = assignmentService;
    }

    // Grade a submission
    @PostMapping("/{submissionId}/grade")
    public String gradeSubmission(@PathVariable Long submissionId,
                                  @RequestParam Integer grade,
                                  @RequestParam String feedback) {

        Submission submission = assignmentService.gradeSubmission(submissionId, grade, feedback);
        Long assignmentId = submission.getAssignment().getId();

        return "redirect:/assignments/" + assignmentId + "/grade";
    }
}

package com.example.Assignment0.controller;

import com.example.Assignment0.model.Assignment;
import com.example.Assignment0.service.AssignmentService;
import com.example.Assignment0.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/courses/{courseId}/assignments")
public class AssignmentController {

    private final AssignmentService assignmentService;
    private final CourseService courseService;

    public AssignmentController(AssignmentService assignmentService,
                                CourseService courseService) {
        this.assignmentService = assignmentService;
        this.courseService = courseService;
    }

    // List assignments for a course
    @GetMapping
    public String listAssignments(@PathVariable Long courseId, Model model) {
        model.addAttribute("course", courseService.getCourse(courseId));
        model.addAttribute("assignments", assignmentService.getAssignmentsForCourse(courseId));
        return "assignment-list";
    }

    // Show create form
    @GetMapping("/new")
    public String newAssignment(@PathVariable Long courseId, Model model) {
        model.addAttribute("courseId", courseId);
        model.addAttribute("assignment", new Assignment());
        return "assignment-form";
    }

    // Handle create WITH PER-FIELD VALIDATION
    @PostMapping
    public String createAssignment(@PathVariable Long courseId,
                                   @ModelAttribute Assignment assignment,
                                   Model model) {

        // TITLE
        if (assignment.getTitle() == null || assignment.getTitle().trim().isEmpty()) {
            model.addAttribute("titleError", "Title is required");
            model.addAttribute("courseId", courseId);
            return "assignment-form";
        }

        // INSTRUCTIONS
        if (assignment.getInstructions() == null || assignment.getInstructions().trim().isEmpty()) {
            model.addAttribute("instructionsError", "Instructions are required");
            model.addAttribute("courseId", courseId);
            return "assignment-form";
        }

        // DUE DATE
        if (assignment.getDueDate() == null) {
            model.addAttribute("dueDateError", "Due date is required");
            model.addAttribute("courseId", courseId);
            return "assignment-form";
        }

        if (assignment.getDueDate().isBefore(LocalDate.now())) {
            model.addAttribute("dueDateError", "Due date must be in the future");
            model.addAttribute("courseId", courseId);
            return "assignment-form";
        }

        // MAX POINTS
        if (assignment.getMaxPoints() == null || assignment.getMaxPoints() <= 0) {
            model.addAttribute("maxPointsError", "Max points must be greater than 0");
            model.addAttribute("courseId", courseId);
            return "assignment-form";
        }

        // SAVE
        Assignment saved = assignmentService.createAssignment(courseId, assignment);
        return "redirect:/assignments/" + saved.getId();
    }

}

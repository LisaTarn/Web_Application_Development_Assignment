package com.example.Assignment0.controller;

import com.example.Assignment0.model.Assignment;
import com.example.Assignment0.service.AssignmentService;
import com.example.Assignment0.service.CourseService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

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

    // Handle create
    @PostMapping
    public String createAssignment(@PathVariable Long courseId,
                                   @ModelAttribute Assignment assignment) {
        Assignment saved = assignmentService.createAssignment(courseId, assignment);
        return "redirect:/assignments/" + saved.getId();
    }
}

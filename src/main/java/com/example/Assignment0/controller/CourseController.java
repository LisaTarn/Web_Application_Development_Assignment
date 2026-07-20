package com.example.Assignment0.controller;

import com.example.Assignment0.model.Course;
import com.example.Assignment0.service.AssignmentService;
import com.example.Assignment0.repository.CourseRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class CourseController {

    private final CourseRepository courseRepository;
    private final AssignmentService assignmentService;

    @Autowired
    public CourseController(CourseRepository courseRepository,
                            AssignmentService assignmentService) {
        this.courseRepository = courseRepository;
        this.assignmentService = assignmentService;
    }

    // Home page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("pageTitle", "CodeCrafters Online Learning Platform");
        return "home";
    }

    // About / Info page
    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("pageTitle", "About CodeCrafters Learning");
        return "about";
    }

    // Show create course form
    @GetMapping("/courses/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        model.addAttribute("pageTitle", "Create New Course");
        return "course-form";
    }

    // Handle form submission
    @PostMapping("/courses")
    public String createCourse(
            @Valid @ModelAttribute("course") Course course,
            BindingResult bindingResult,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("pageTitle", "Create New Course");
            return "course-form";
        }

        Course saved = courseRepository.save(course);
        return "redirect:/courses/" + saved.getId();
    }

    // Show single course + assignments
    @GetMapping("/courses/{id}")
    public String viewCourse(@PathVariable Long id, Model model) {

        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid course ID: " + id));

        model.addAttribute("course", course);
        model.addAttribute("assignments", assignmentService.getAssignmentsForCourse(id));
        model.addAttribute("pageTitle", "Course Details");

        return "course-detail";
    }

    // List view with search & sort
    @GetMapping("/courses")
    public String listCourses(
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String level,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "title") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            Model model
    ) {
        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable = PageRequest.of(page, 5, sort);

        Page<Course> coursePage;

        if (category != null && !category.isBlank() &&
                level != null && !level.isBlank()) {
            coursePage = courseRepository
                    .findByCategoryIgnoreCaseAndLevelIgnoreCase(category, level, pageable);
        } else if (category != null && !category.isBlank()) {
            coursePage = courseRepository.findByCategoryIgnoreCase(category, pageable);
        } else if (level != null && !level.isBlank()) {
            coursePage = courseRepository.findByLevelIgnoreCase(level, pageable);
        } else {
            coursePage = courseRepository.findAll(pageable);
        }

        model.addAttribute("coursePage", coursePage);
        model.addAttribute("category", category);
        model.addAttribute("level", level);
        model.addAttribute("sortBy", sortBy);
        model.addAttribute("direction", direction);
        model.addAttribute("pageTitle", "Courses");

        return "course-list";
    }
}

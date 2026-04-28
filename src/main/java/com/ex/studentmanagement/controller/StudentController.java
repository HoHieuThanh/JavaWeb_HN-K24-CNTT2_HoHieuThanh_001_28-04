package com.ex.studentmanagement.controller;

import com.ex.studentmanagement.model.entity.Student;
import com.ex.studentmanagement.service.StudentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService service;

    @GetMapping
    public String listStudents(
            @RequestParam(defaultValue = "") String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "id") String sortField,
            @RequestParam(defaultValue = "desc") String sortDir,
            Model model
    ) {

        Sort sort = sortDir.equals("asc") ?
                Sort.by(sortField).ascending() :
                Sort.by(sortField).descending();

        Pageable pageable = PageRequest.of(page, size, sort);

        Page<Student> studentPage = service.getAll(keyword, pageable);

        model.addAttribute("studentPage", studentPage);
        model.addAttribute("students", studentPage.getContent());
        model.addAttribute("keyword", keyword);

        model.addAttribute("sortField", sortField);
        model.addAttribute("sortDir", sortDir);
        model.addAttribute("reverseSortDir", sortDir.equals("asc") ? "desc" : "asc");

        return "student/list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("action", "add");
        return "student/form";
    }

    @PostMapping("/add")
    public String createStudent(
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model
    ) {

        if (result.hasErrors()) {
            model.addAttribute("action", "add");
            return "student/form";
        }

        try {
            service.create(student);
        } catch (RuntimeException e) {

            if (e.getMessage().contains("Email")) {
                result.rejectValue("email", "error.student", e.getMessage());
            } else if (e.getMessage().contains("Mã SV")) {
                result.rejectValue("studentCode", "error.student", e.getMessage());
            }

            model.addAttribute("action", "add");
            return "student/form";
        }


        return "redirect:/students";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {

        Student student = service.getById(id);

        model.addAttribute("student", student);
        model.addAttribute("action", "edit");

        return "student/form";
    }

    @PostMapping("/edit/{id}")
    public String updateStudent(
            @PathVariable Long id,
            @Valid @ModelAttribute("student") Student student,
            BindingResult result,
            Model model
    ) {

        if (result.hasErrors()) {
            model.addAttribute("action", "edit");
            return "student/form";
        }

        try {
            service.update(id, student);
        } catch (RuntimeException ex) {
            result.rejectValue("studentCode", "error.student", ex.getMessage());
            model.addAttribute("action", "edit");
            return "student/form";
        }

        return "redirect:/students";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        service.delete(id);
        return "redirect:/students";
    }

}
